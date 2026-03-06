package com.fportal.web.controller.system;

import java.util.*;
import javax.servlet.http.HttpServletResponse;

import com.fportal.common.core.domain.entity.SysDept;
import com.fportal.common.utils.SelectArrayItem;
import com.fportal.common.utils.SelectUtils;
import com.fportal.common.utils.TimeUnits;
import com.fportal.common.utils.reflect.ReflectUtils;
import com.fportal.system.domain.*;
import com.fportal.system.service.*;
import com.influxdb.client.InfluxDBClient;
import com.influxdb.client.InfluxDBClientFactory;
import com.influxdb.query.FluxRecord;
import com.influxdb.query.FluxTable;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.fportal.common.annotation.Log;
import com.fportal.common.core.controller.BaseController;
import com.fportal.common.core.domain.AjaxResult;
import com.fportal.common.enums.BusinessType;
import com.fportal.common.utils.poi.ExcelUtil;
import com.fportal.common.core.page.TableDataInfo;

/**
 * 计量仪表Controller
 * 
 * @author zhouyh
 * @date 2025-04-28
 */
@RestController
@RequestMapping("/ems/energymeters")
public class EmsMetersController extends BaseController
{
    @Autowired
    private IEmsMetersService emsMetersService;
    @Autowired
    private ISysNodeTypeService sysNodeTypeService;//仪表类型
    @Autowired
    private IEmsEnergyService emsEnergyService;
    @Autowired
    private ISysDeptService deptService;
    @Autowired
    private IEmsMeterparamsService emsMeterparamsService;

    @Value("${influxdb.url}")
    private String url;
    @Value("${influxdb.token}")
    private String token;
    @Value("${influxdb.org}")
    private String org;
    @Value("${influxdb.bucket}")
    private String bucket;
    /**
     * 查询计量仪表列表
     */
    @PreAuthorize("@ss.hasPermi('ems:energymeters:list')")
    @GetMapping("/list")
    public TableDataInfo list(EmsMeters emsMeters)
    {
        //String un=  ReflectUtils.<String>invokeGetter(user,"userName");
        startPage();
        List<EmsMeters> list = emsMetersService.selectEmsMetersList(emsMeters);

        return getDataTable(list);
    }
    ////获取计量类型下拉
    @PreAuthorize("@ss.hasPermi('ems:energymeters:list')")
    @GetMapping("/metertypeselect")
    public AjaxResult getMeterTypeSelect(){
        AjaxResult ajax = AjaxResult.success();
        SysNodeType sysNodeType=new SysNodeType();
        //计量器具
        sysNodeType.setNodeClassId(1004L);
        List<SysNodeType> list=sysNodeTypeService.selectSysNodeTypeList(sysNodeType);
         List<SelectArrayItem> rl= SelectUtils.ConvertSelectArray(list,"nodeTypeId","nodeType");
        ajax.put(AjaxResult.DATA_TAG,rl);
        return ajax;
    }
    ////获取能源类型下拉
    @PreAuthorize("@ss.hasPermi('ems:energymeters:list')")
    @GetMapping("/energyselect")
    public AjaxResult getEnergySelect(){
        AjaxResult ajax = AjaxResult.success();
        EmsEnergy emsEnergy=new EmsEnergy();
        List<EmsEnergy> list= emsEnergyService.selectEmsEnergyList(emsEnergy);
        List<SelectArrayItem> rl= SelectUtils.ConvertSelectArray(list,"id","energyname");
        ajax.put(AjaxResult.DATA_TAG,rl);
        return ajax;
    }


    /**
     * 导出计量仪表列表
     */
    @PreAuthorize("@ss.hasPermi('ems:energymeters:export')")
    @Log(title = "计量仪表", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, EmsMeters emsMeters)
    {
        List<EmsMeters> list = emsMetersService.selectEmsMetersList(emsMeters);
        ExcelUtil<EmsMeters> util = new ExcelUtil<EmsMeters>(EmsMeters.class);
        util.exportExcel(response, list, "计量仪表数据");
    }

    /**
     * 获取计量仪表详细信息
     */
    @PreAuthorize("@ss.hasPermi('ems:energymeters:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(emsMetersService.selectEmsMetersById(id));
    }

    /**
     * 新增计量仪表
     */
    @PreAuthorize("@ss.hasPermi('ems:energymeters:add')")
    @Log(title = "计量仪表", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody EmsMeters emsMeters)
    {
        return toAjax(emsMetersService.insertEmsMeters(emsMeters));
    }

    /**
     * 修改计量仪表
     */
    @PreAuthorize("@ss.hasPermi('ems:energymeters:edit')")
    @Log(title = "计量仪表", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody EmsMeters emsMeters)
    {
        return toAjax(emsMetersService.updateEmsMeters(emsMeters));
    }

    /**
     * 删除计量仪表
     */
    @PreAuthorize("@ss.hasPermi('ems:energymeters:remove')")
    @Log(title = "计量仪表", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(emsMetersService.deleteEmsMetersByIds(ids));
    }

//    /**
//     * 获取【组织机构树列表】列表
//     */
//    @PreAuthorize("@ss.hasPermi('ems:energymeters:list')")
//    @GetMapping("/orgTree")
//    public AjaxResult orgTree(SysDept dept)
//    {
//        return success(deptService.selectOrgTreeList(dept));
//    }

    /**
     * 获取【仪表相关的组织机构树列表】列表
     */
    @PreAuthorize("@ss.hasPermi('ems:energymeters:list')")
    @GetMapping("/meterOrgTree")
    public AjaxResult meterOrgTree(SysDept dept)
    {
        return success(deptService.selectMeterOrgTreeList(dept));
    }


    //【仪表参数】

    /**
     * 查询仪表参数列表
     */
    @PreAuthorize("@ss.hasPermi('ems:energymeters:paramlist')")
    @GetMapping("/paramlist")
    public TableDataInfo listParam(EmsMeterparams emsMeterparams)
    {
        startPage();
        List<EmsMeterparams> list = emsMeterparamsService.selectEmsMeterparamsList(emsMeterparams);
        return getDataTable(list);
    }
    /**
     * 查询验证单单个仪表[历史]记录
     */
    @PreAuthorize("@ss.hasPermi('ems:energymeters:paramlist')")
    @GetMapping("/meterHistory")
    public AjaxResult historyMeter(EmsMeterparams emsMeterparams) {
        AjaxResult ajax = AjaxResult.success();
        emsMeterparams.setParamstate(1L);
        List<EmsMeterparams> listParams = emsMeterparamsService.selectEmsMeterparamsList(emsMeterparams);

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
            for (EmsMeterparams param : listParams) {
                Map<String, String> p = new HashMap<>();
                p.put("name", param.getParamcaption());
                p.put("value", param.getParamcode());
                listHead.add(p);
            }
        }
        //截止时间需要加1s[截止时间是开区间]
        Date endTime= TimeUnits.getDateMs(emsMeterparams.getParamHistoryEndTime(),1000);
        StringBuilder sb = new StringBuilder();
        sb.append("from(bucket: \"" + bucket + "\")");
        sb.append("|>range(start: " + TimeUnits.parseDateByFormat(emsMeterparams.getParamHistoryStartTime(), "yyyy-MM-dd'T'HH:mm:ss") + "+08:00, stop: " + TimeUnits.parseDateByFormat(endTime, "yyyy-MM-dd'T'HH:mm:ss") + "+08:00)");
        sb.append("|> filter(fn: (r) => r[\"_measurement\"] == \"opcua_merterid_" + emsMeterparams.getMeterid() + "\")");
        //sb.append("|>pivot(rowKey:[\"_time\"],columnKey:[\"_field\"],valueColumn:\"_value\")");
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
     * 导出仪表参数列表
     */
    @PreAuthorize("@ss.hasPermi('ems:energymeters:paramexport')")
    @Log(title = "仪表参数", businessType = BusinessType.EXPORT)
    @PostMapping("/paramexport")
    public void exportParam(HttpServletResponse response, EmsMeterparams emsMeterparams)
    {
        List<EmsMeterparams> list = emsMeterparamsService.selectEmsMeterparamsList(emsMeterparams);
        ExcelUtil<EmsMeterparams> util = new ExcelUtil<EmsMeterparams>(EmsMeterparams.class);
        util.exportExcel(response, list, "仪表参数数据");
    }

    /**
     * 获取仪表参数详细信息
     */
    @PreAuthorize("@ss.hasPermi('ems:energymeters:paramquery')")
    @GetMapping(value = "/paramquery/{id}")
    public AjaxResult getParamInfo(@PathVariable("id") Long id)
    {
        return success(emsMeterparamsService.selectEmsMeterparamsById(id));
    }

    /**
     * 新增仪表参数
     */
    @PreAuthorize("@ss.hasPermi('ems:energymeters:paramadd')")
    @Log(title = "仪表参数", businessType = BusinessType.INSERT)
    @PostMapping("/paramadd")
    public AjaxResult addParam(@RequestBody EmsMeterparams emsMeterparams)
    {
        return toAjax(emsMeterparamsService.insertEmsMeterparams(emsMeterparams));
    }

    /**
     * 修改仪表参数
     */
    @PreAuthorize("@ss.hasPermi('ems:energymeters:paramedit')")
    @Log(title = "仪表参数", businessType = BusinessType.UPDATE)
    @PutMapping("/paramedit")
    public AjaxResult editParam(@RequestBody EmsMeterparams emsMeterparams)
    {
        return toAjax(emsMeterparamsService.updateEmsMeterparams(emsMeterparams));
    }

    /**
     * 删除仪表参数
     */
    @PreAuthorize("@ss.hasPermi('ems:energymeters:paramremove')")
    @Log(title = "仪表参数", businessType = BusinessType.DELETE)
    @DeleteMapping("/paramremove/{ids}")
    public AjaxResult removeParam(@PathVariable Long[] ids)
    {
        return toAjax(emsMeterparamsService.deleteEmsMeterparamsByIds(ids));
    }
}
