package com.fportal.web.controller.system;

import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.fportal.common.core.domain.entity.SysUser;
import com.fportal.common.core.domain.model.LoginUser;
import com.fportal.common.utils.BusiTimeUtils;
import com.fportal.common.utils.SecurityUtils;
import com.fportal.common.utils.SelectArrayItem;
import com.fportal.common.utils.SelectUtils;
import com.fportal.common.utils.bean.DateTimeObject;
import com.fportal.system.domain.*;
import com.fportal.system.service.*;
import org.joda.time.DateTime;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.fportal.common.annotation.Log;
import com.fportal.common.core.controller.BaseController;
import com.fportal.common.core.domain.AjaxResult;
import com.fportal.common.enums.BusinessType;
import com.fportal.common.utils.poi.ExcelUtil;
import com.fportal.common.core.page.TableDataInfo;

/**
 * 计量表月能耗Controller
 * 
 * @author chengp
 * @date 2025-07-04
 */
@RestController
@RequestMapping("/ems/meterenergymonthdata")
public class EmsMeterenergymonthdataController extends BaseController
{
    @Autowired
    private IEmsMeterenergymonthdataService emsMeterenergymonthdataService;
    /**
     * 查询计量表月能耗列表
     */
    @PreAuthorize("@ss.hasPermi('ems:meterenergymonthdata:list')")
    @GetMapping("/list")
    public TableDataInfo list(EmsMeterenergymonthdata emsMeterenergymonthdata)
    {
        startPage();
        List<EmsMeterenergymonthdata> list = emsMeterenergymonthdataService.selectEmsMeterenergymonthdataList(emsMeterenergymonthdata);
        return getDataTable(list);
    }

    /**
     * 导出计量表月能耗列表
     */
    @PreAuthorize("@ss.hasPermi('ems:meterenergymonthdata:export')")
    @Log(title = "计量表月能耗", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, EmsMeterenergymonthdata emsMeterenergymonthdata)
    {
        List<EmsMeterenergymonthdata> list = emsMeterenergymonthdataService.selectEmsMeterenergymonthdataList(emsMeterenergymonthdata);
        ExcelUtil<EmsMeterenergymonthdata> util = new ExcelUtil<EmsMeterenergymonthdata>(EmsMeterenergymonthdata.class);
        util.exportExcel(response, list, "计量表月能耗数据");
    }

    /**
     * 获取计量表月能耗详细信息
     */
    @PreAuthorize("@ss.hasPermi('ems:meterenergymonthdata:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(emsMeterenergymonthdataService.selectEmsMeterenergymonthdataById(id));
    }

    @Autowired
    private BusiTimeUtils busiTimeUtils;

    @PreAuthorize("@ss.hasPermi('ems:meterenergymonthdata:getDate')")
    @GetMapping("/processTime/{date}")
    public AjaxResult processTime(@PathVariable String date) throws ParseException, SQLException, ClassNotFoundException {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        DateTimeObject dt = busiTimeUtils.GetTimeSection("月",busiTimeUtils.toDateTime(sdf.parse(date)));
        AjaxResult ajax = AjaxResult.success();
        ajax.put("startTime",dt.getStartTime().toDate());
        ajax.put("endTime",dt.getEndTime().toDate());
//        System.out.println(dt.getStartTime().toDate());
//        System.out.println(dt.getEndTime().toDate());
        return ajax;
    }
    /**
     * 新增计量表月能耗
     */
    @PreAuthorize("@ss.hasPermi('ems:meterenergymonthdata:add')")
    @Log(title = "计量表月能耗", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody EmsMeterenergymonthdata emsMeterenergymonthdata)
    {
        LoginUser loginUser = SecurityUtils.getLoginUser();
        SysUser user = loginUser.getUser();
        emsMeterenergymonthdata.setModifyuserame(user.getNickName());
        emsMeterenergymonthdata.setModifytime(new Date());
        return toAjax(emsMeterenergymonthdataService.insertEmsMeterenergymonthdata(emsMeterenergymonthdata));
    }

    /**
     * 修改计量表月能耗
     */
    @PreAuthorize("@ss.hasPermi('ems:meterenergymonthdata:edit')")
    @Log(title = "计量表月能耗", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody EmsMeterenergymonthdata emsMeterenergymonthdata)
    {
        LoginUser loginUser = SecurityUtils.getLoginUser();
        SysUser user = loginUser.getUser();
        emsMeterenergymonthdata.setModifyuserame(user.getNickName());
        emsMeterenergymonthdata.setModifytime(new Date());
        return toAjax(emsMeterenergymonthdataService.updateEmsMeterenergymonthdata(emsMeterenergymonthdata));
    }

    /**
     * 删除计量表月能耗
     */
    @PreAuthorize("@ss.hasPermi('ems:meterenergymonthdata:remove')")
    @Log(title = "计量表月能耗", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(emsMeterenergymonthdataService.deleteEmsMeterenergymonthdataByIds(ids));
    }
}
