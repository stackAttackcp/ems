package com.fportal.web.controller.system;

import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.fportal.common.core.domain.entity.SysDept;
import com.fportal.common.utils.BusiTimeUtils;
import com.fportal.common.utils.bean.DateTimeObject;
import com.fportal.system.service.ISysDeptService;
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
import com.fportal.system.domain.EmsProudctdaydata;
import com.fportal.system.service.IEmsProudctdaydataService;
import com.fportal.common.utils.poi.ExcelUtil;
import com.fportal.common.core.page.TableDataInfo;

/**
 * 节点产品日数据Controller
 * 
 * @author zhouyh
 * @date 2025-06-27
 */
@RestController
@RequestMapping("/ems/proudctdaydata")
public class EmsProudctdaydataController extends BaseController
{
    @Autowired
    private IEmsProudctdaydataService emsProudctdaydataService;

    /**
     * 查询节点产品日数据列表
     */
    @PreAuthorize("@ss.hasPermi('ems:proudctdaydata:list')")
    @GetMapping("/list")
    public TableDataInfo list(EmsProudctdaydata emsProudctdaydata)
    {
        startPage();
        List<EmsProudctdaydata> list = emsProudctdaydataService.selectEmsProudctdaydataList(emsProudctdaydata);
        return getDataTable(list);
    }

    /**
     * 导出节点产品日数据列表
     */
    @PreAuthorize("@ss.hasPermi('ems:proudctdaydata:export')")
    @Log(title = "节点产品日数据", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, EmsProudctdaydata emsProudctdaydata)
    {
        List<EmsProudctdaydata> list = emsProudctdaydataService.selectEmsProudctdaydataList(emsProudctdaydata);
        ExcelUtil<EmsProudctdaydata> util = new ExcelUtil<EmsProudctdaydata>(EmsProudctdaydata.class);
        util.exportExcel(response, list, "节点产品日数据数据");
    }

    /**
     * 获取节点产品日数据详细信息
     */
    @PreAuthorize("@ss.hasPermi('ems:proudctdaydata:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(emsProudctdaydataService.selectEmsProudctdaydataById(id));
    }

    /**
     * 新增节点产品日数据
     */
    @PreAuthorize("@ss.hasPermi('ems:proudctdaydata:add')")
    @Log(title = "节点产品日数据", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody EmsProudctdaydata emsProudctdaydata)
    {
        return toAjax(emsProudctdaydataService.insertEmsProudctdaydata(emsProudctdaydata));
    }

    /**
     * 修改节点产品日数据
     */
    @PreAuthorize("@ss.hasPermi('ems:proudctdaydata:edit')")
    @Log(title = "节点产品日数据", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody EmsProudctdaydata emsProudctdaydata)
    {
        return toAjax(emsProudctdaydataService.updateEmsProudctdaydata(emsProudctdaydata));
    }

    /**
     * 删除节点产品日数据
     */
    @PreAuthorize("@ss.hasPermi('ems:proudctdaydata:remove')")
    @Log(title = "节点产品日数据", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(emsProudctdaydataService.deleteEmsProudctdaydataByIds(ids));
    }
    @Autowired
    private BusiTimeUtils busiTimeUtils;
    @PreAuthorize("@ss.hasPermi('ems:proudctdaydata:list')")
    @GetMapping("/processTime/{date}")
    public AjaxResult processTime(@PathVariable String date) throws ParseException, SQLException, ClassNotFoundException {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        DateTimeObject dt = busiTimeUtils.GetTimeSection("日",busiTimeUtils.toDateTime(sdf.parse(date)));
        AjaxResult ajax = AjaxResult.success();
        ajax.put("startTime",dt.getStartTime().toDate());
        ajax.put("endTime",dt.getEndTime().toDate());
        System.out.println(dt.getStartTime().toDate());
        System.out.println(dt.getEndTime().toDate());

        return ajax;
    }
}
