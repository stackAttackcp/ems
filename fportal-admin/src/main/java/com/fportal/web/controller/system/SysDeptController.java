package com.fportal.web.controller.system;

import com.fportal.common.annotation.Log;
import com.fportal.common.constant.UserConstants;
import com.fportal.common.core.controller.BaseController;
import com.fportal.common.core.domain.AjaxResult;
import com.fportal.common.core.domain.entity.SysDept;
import com.fportal.common.core.page.TableDataInfo;
import com.fportal.common.enums.BusinessType;
import com.fportal.common.utils.StringUtils;
import com.fportal.common.utils.TimeUnits;
import com.fportal.common.utils.poi.ExcelUtil;
import com.fportal.system.domain.EmsNodeparams;
import com.fportal.system.domain.SysNodeClass;
import com.fportal.system.domain.SysNodeType;
import com.fportal.system.domain.SysUploadFile;
import com.fportal.system.service.IEmsNodeparamsService;
import com.fportal.system.service.ISysDeptService;
import com.fportal.system.service.ISysNodeClassService;
import com.fportal.system.service.ISysNodeTypeService;
import com.influxdb.client.InfluxDBClient;
import com.influxdb.client.InfluxDBClientFactory;
import com.influxdb.query.FluxRecord;
import com.influxdb.query.FluxTable;
import org.apache.commons.lang3.ArrayUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 节点信息
 *
 * @author ruoyi
 */
@RestController
@RequestMapping("/system/dept")
public class SysDeptController extends BaseController
{
    @Autowired
    private ISysDeptService deptService;
    @Autowired
    private ISysNodeClassService sysNodeClassService;
    @Autowired
    private ISysNodeTypeService sysNodeTypeService;
    @Autowired
    private IEmsNodeparamsService emsNodeparamsService;

    @Value("${influxdb.url}")
    private String url;
    @Value("${influxdb.token}")
    private String token;
    @Value("${influxdb.org}")
    private String org;
    @Value("${influxdb.bucket}")
    private String bucket;
    /**
     * 获取节点列表
     */
    @PreAuthorize("@ss.hasPermi('system:dept:list')")
    @GetMapping("/list")
    public AjaxResult list(SysDept dept)
    {
        List<SysDept> depts = deptService.selectDeptList(dept);
        return success(depts);
    }

    @PreAuthorize("@ss.hasPermi('system:dept:list')")
    @GetMapping("/deptselect")
    public AjaxResult getSysDeptList(){
        AjaxResult ajax = AjaxResult.success();
        SysDept dept=new SysDept();
        List<SysDept> list=deptService.selectDeptList(dept);
        ajax.put(AjaxResult.DATA_TAG,list);
        return ajax;
    }
    /**
     * 查询节点列表（排除节点）
     */
    @PreAuthorize("@ss.hasPermi('system:dept:list')")
    @GetMapping("/list/exclude/{deptId}")
    public AjaxResult excludeChild(@PathVariable(value = "deptId", required = false) Long deptId)
    {
        List<SysDept> depts = deptService.selectDeptList(new SysDept());
        depts.removeIf(d -> d.getDeptId().intValue() == deptId || ArrayUtils.contains(StringUtils.split(d.getAncestors(), ","), deptId + ""));
        return success(depts);
    }

    @PreAuthorize("@ss.hasPermi('system:dept:list')")
    @GetMapping("/nodeclasslist")
    public AjaxResult getSysNodeClassList(){
        AjaxResult ajax = AjaxResult.success();
        SysNodeClass sysNodeClass=new SysNodeClass();
        sysNodeClass.setInUse("1");
        List<SysNodeClass> list=sysNodeClassService.selectSysNodeClassList(sysNodeClass);
        if(list!=null&&list.size()>0){
            //过滤掉计量器具113
            list=   list.stream().filter(r -> r.getNodeClassId()!=1004L).collect(Collectors.toList());
        }
        ajax.put(AjaxResult.DATA_TAG,list);
        return ajax;
    }
    @PreAuthorize("@ss.hasPermi('system:dept:list')")
    @GetMapping("/nodetypelist")
    public AjaxResult getSysNodeTypeList(Long nodeClassId){
        AjaxResult ajax = AjaxResult.success();
        List<SysNodeType> list=sysNodeTypeService.selectSysNodeTypeListByNodeClassId(nodeClassId);
        ajax.put(AjaxResult.DATA_TAG,list);
        return ajax;
    }


    /**
     * 根据节点编号获取详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:dept:query')")
    @GetMapping(value = "/{deptId}")
    public AjaxResult getInfo(@PathVariable Long deptId)
    {
        deptService.checkDeptDataScope(deptId);
        return success(deptService.selectDeptById(deptId));
    }

    /**
     * 新增节点
     */
    @PreAuthorize("@ss.hasPermi('system:dept:add')")
    @Log(title = "节点管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated @RequestBody SysDept dept)
    {
        if (!deptService.checkDeptNameUnique(dept))
        {
            return error("新增节点'" + dept.getDeptName() + "'失败，节点名称已存在");
        }
        dept.setCreateBy(getUsername());
        return toAjax(deptService.insertDept(dept));
    }

    /**
     * 修改节点
     */
    @PreAuthorize("@ss.hasPermi('system:dept:edit')")
    @Log(title = "节点管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@Validated @RequestBody SysDept dept)
    {
        Long deptId = dept.getDeptId();
        deptService.checkDeptDataScope(deptId);
        if (!deptService.checkDeptNameUnique(dept))
        {
            return error("修改节点'" + dept.getDeptName() + "'失败，节点名称已存在");
        }
        else if (dept.getParentId().equals(deptId))
        {
            return error("修改节点'" + dept.getDeptName() + "'失败，上级节点不能是自己");
        }
        else if (StringUtils.equals(UserConstants.DEPT_DISABLE, dept.getStatus()) && deptService.selectNormalChildrenDeptById(deptId) > 0)
        {
            return error("该节点包含未停用的子节点！");
        }
        dept.setUpdateBy(getUsername());
        return toAjax(deptService.updateDept(dept));
    }

    /**
     * 删除节点
     */
    @PreAuthorize("@ss.hasPermi('system:dept:remove')")
    @Log(title = "节点管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{deptId}")
    public AjaxResult remove(@PathVariable Long deptId)
    {
        if (deptService.hasChildByDeptId(deptId))
        {
            return warn("存在下级节点,不允许删除");
        }
        if (deptService.checkDeptExistUser(deptId))
        {
            return warn("节点存在用户,不允许删除");
        }
        deptService.checkDeptDataScope(deptId);
        return toAjax(deptService.deleteDeptById(deptId));
    }
    //节点参数

    /**
     * 查询节点参数列表
     */
    @PreAuthorize("@ss.hasPermi('system:dept:paramlist')")
    @GetMapping("/paramlist")
    public TableDataInfo paramList(EmsNodeparams emsNodeparams)
    {
        startPage();
        List<EmsNodeparams> list = emsNodeparamsService.selectEmsNodeparamsList(emsNodeparams);
        return getDataTable(list);
    }
    //设备历史数据
    @PreAuthorize("@ss.hasPermi('system:dept:paramlist')")
    @GetMapping("/deviceHistory")
    public AjaxResult historyDevice(EmsNodeparams emsNodeparams) {
        AjaxResult ajax = AjaxResult.success();
        //EmsNodeparams emsNodeparams=new EmsNodeparams();
        emsNodeparams.setParamstate(1L);
        //emsNodeparams.setNodeid(labCheckBillDevice.getDeviceId());
        List<EmsNodeparams> listParams = emsNodeparamsService.selectEmsNodeparamsList(emsNodeparams);
        ArrayList<Map<String, String>> listHead = new ArrayList<>();
        Map<String, String> pt1 = new HashMap<>();
        pt1.put("name", "序号");
        pt1.put("value", "id");
        listHead.add(pt1);
        Map<String, String> pt = new HashMap<>();
        pt.put("name", "时间");
        pt.put("value", "dataTime");
        listHead.add(pt);

        if (listParams != null && listParams.size() > 0) {
            for (EmsNodeparams param : listParams) {
                Map<String, String> p=new HashMap<>();
                p.put("name",param.getParamcaption());
                p.put("value",param.getParamcode());
                listHead.add(p);
            }
        }
        Date endTime= TimeUnits.getDateMs(emsNodeparams.getParamHistoryEndTime(),1000);
        StringBuilder sb = new StringBuilder();
        sb.append("from(bucket: \"" + bucket + "\")");
        sb.append("|>range(start: " + TimeUnits.parseDateByFormat(emsNodeparams.getParamHistoryStartTime(), "yyyy-MM-dd'T'HH:mm:ss") + "+08:00, stop: " + TimeUnits.parseDateByFormat(endTime, "yyyy-MM-dd'T'HH:mm:ss") + "+08:00)");
        sb.append("|> filter(fn: (r) => r[\"_measurement\"] == \"opcua_deviceid_" + emsNodeparams.getNodeid() + "\")");
        // sb.append("|>pivot(rowKey:[\"_time\"],columnKey:[\"_field\"],valueColumn:\"_value\")");
        sb.append("|> timeShift(duration:8h)");
        InfluxDBClient influxDBClient = null;
        influxDBClient = InfluxDBClientFactory.create(url, token.toCharArray());
        List<FluxTable> tables = influxDBClient.getQueryApi().query(sb.toString(), org);
        //数据集合
        List<Map<String, Object>> dataList = new ArrayList<>();
        Map<String, Map<String, Object>> timeMap = new HashMap<>();
        int i = 0;
        String tempTime = "";
        for (FluxTable table : tables) {
            for (FluxRecord record : table.getRecords()) {

                Map<String, Object> obj = record.getValues();
                Map<String, Object> res = null;
                String time = obj.get("_time").toString().replace("T", " ").replace("Z", "");
                if (timeMap.keySet().contains(time)) {
                    res = timeMap.get(time);
                } else {
                    //新增
                    i++;
                    res = new HashMap<>();
                    res.put("dataTime", time);
                    res.put("id", i);
                    timeMap.put(time, res);
                    dataList.add(res);
                }
                res.put(obj.get("_field").toString(), obj.get("_value"));
                //dataList.add(res);
            }
        }
        HashMap resultMap = new HashMap();
        resultMap.put("dataList", dataList);
        resultMap.put("titleList", listHead);
        ajax.put(AjaxResult.DATA_TAG, resultMap);

        return ajax;
    }
    /**
     * 导出节点参数列表
     */
    @PreAuthorize("@ss.hasPermi('system:dept:paramexport')")
    @Log(title = "节点参数", businessType = BusinessType.EXPORT)
    @PostMapping("/paramexport")
    public void paramExport(HttpServletResponse response, EmsNodeparams emsNodeparams)
    {
        List<EmsNodeparams> list = emsNodeparamsService.selectEmsNodeparamsList(emsNodeparams);
        ExcelUtil<EmsNodeparams> util = new ExcelUtil<EmsNodeparams>(EmsNodeparams.class);
        util.exportExcel(response, list, "节点参数数据");
    }

    /**
     * 获取节点参数详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:dept:paramquery')")
    @GetMapping(value = "/paramquery/{id}")
    public AjaxResult getParamInfo(@PathVariable("id") Long id)
    {
        return success(emsNodeparamsService.selectEmsNodeparamsById(id));
    }

    /**
     * 新增节点参数
     */
    @PreAuthorize("@ss.hasPermi('system:dept:paramadd')")
    @Log(title = "节点参数", businessType = BusinessType.INSERT)
    @PostMapping("/paramadd")
    public AjaxResult paramAdd(@RequestBody EmsNodeparams emsNodeparams)
    {
        return toAjax(emsNodeparamsService.insertEmsNodeparams(emsNodeparams));
    }

    /**
     * 修改节点参数
     */
    @PreAuthorize("@ss.hasPermi('system:dept:paramedit')")
    @Log(title = "节点参数", businessType = BusinessType.UPDATE)
    @PutMapping("/paramedit")
    public AjaxResult paramEdit(@RequestBody EmsNodeparams emsNodeparams)
    {
        return toAjax(emsNodeparamsService.updateEmsNodeparams(emsNodeparams));
    }

    /**
     * 删除节点参数
     */
    @PreAuthorize("@ss.hasPermi('system:dept:paramremove')")
    @Log(title = "节点参数", businessType = BusinessType.DELETE)
    @DeleteMapping("paramremove/{ids}")
    public AjaxResult paramRemove(@PathVariable Long[] ids)
    {
        return toAjax(emsNodeparamsService.deleteEmsNodeparamsByIds(ids));
    }
}
