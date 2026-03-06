package com.fportal.web.controller.system;

import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.fportal.common.core.domain.entity.SysUser;
import com.fportal.common.core.domain.model.LoginUser;
import com.fportal.common.utils.*;
import com.fportal.common.utils.bean.DateTimeObject;
import com.fportal.system.domain.*;
import com.fportal.system.service.*;
import org.joda.time.DateTime;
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
 * 计量表班能耗Controller
 * 
 * @author chengp
 * @date 2025-07-07
 */
@RestController
@RequestMapping("/ems/meterenergyteamdata")
public class EmsMeterenergyteamdataController extends BaseController
{
    @Autowired
    private IEmsMeterenergyteamdataService emsMeterenergyteamdataService;
    /**
     * 查询计量表班能耗列表
     */
    @PreAuthorize("@ss.hasPermi('ems:meterenergyteamdata:list')")
    @GetMapping("/list")
    public TableDataInfo list(EmsMeterenergyteamdata emsMeterenergyteamdata)
    {
        startPage();
        List<EmsMeterenergyteamdata> list = emsMeterenergyteamdataService.selectEmsMeterenergyteamdataList(emsMeterenergyteamdata);
        return getDataTable(list);
    }

    /**
     * 导出计量表班能耗列表
     */
    @PreAuthorize("@ss.hasPermi('ems:meterenergyteamdata:export')")
    @Log(title = "计量表班能耗", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, EmsMeterenergyteamdata emsMeterenergyteamdata)
    {
        List<EmsMeterenergyteamdata> list = emsMeterenergyteamdataService.selectEmsMeterenergyteamdataList(emsMeterenergyteamdata);
        ExcelUtil<EmsMeterenergyteamdata> util = new ExcelUtil<EmsMeterenergyteamdata>(EmsMeterenergyteamdata.class);
        util.exportExcel(response, list, "计量表班能耗数据");
    }
    @Autowired
    private BusiTimeUtils busiTimeUtils;
    @PreAuthorize("@ss.hasPermi('ems:meterenergyteamdata:getDate')")
    @GetMapping("/processTime/{date}")
    public AjaxResult processTime(@PathVariable String date) throws ParseException, SQLException, ClassNotFoundException {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        DateTimeObject dt = busiTimeUtils.GetTimeSection("班",busiTimeUtils.toDateTime(sdf.parse(date)));
        AjaxResult ajax = AjaxResult.success();
        ajax.put("startTime",dt.getStartTime().toDate());
        ajax.put("endTime",dt.getEndTime().toDate());
//        System.out.println(dt.getStartTime().toDate());
//        System.out.println(dt.getEndTime().toDate());
        return ajax;
    }
    /**
     * 获取计量表班能耗详细信息
     */
    @PreAuthorize("@ss.hasPermi('ems:meterenergyteamdata:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(emsMeterenergyteamdataService.selectEmsMeterenergyteamdataById(id));
    }
    /**
     * 新增计量表班能耗
     */
    @PreAuthorize("@ss.hasPermi('ems:meterenergyteamdata:add')")
    @Log(title = "计量表班能耗", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody EmsMeterenergyteamdata emsMeterenergyteamdata)
    {
        LoginUser loginUser = SecurityUtils.getLoginUser();
        SysUser user = loginUser.getUser();
        emsMeterenergyteamdata.setModifyuserame(user.getNickName());
        emsMeterenergyteamdata.setModifytime(new Date());
        return toAjax(emsMeterenergyteamdataService.insertEmsMeterenergyteamdata(emsMeterenergyteamdata));
    }

    /**
     * 修改计量表班能耗
     */
    @PreAuthorize("@ss.hasPermi('ems:meterenergyteamdata:edit')")
    @Log(title = "计量表班能耗", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody EmsMeterenergyteamdata emsMeterenergyteamdata)
    {
        LoginUser loginUser = SecurityUtils.getLoginUser();
        SysUser user = loginUser.getUser();
        emsMeterenergyteamdata.setModifyuserame(user.getNickName());
        emsMeterenergyteamdata.setModifytime(new Date());
        return toAjax(emsMeterenergyteamdataService.updateEmsMeterenergyteamdata(emsMeterenergyteamdata));
    }

    /**
     * 删除计量表班能耗
     */
    @PreAuthorize("@ss.hasPermi('ems:meterenergyteamdata:remove')")
    @Log(title = "计量表班能耗", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(emsMeterenergyteamdataService.deleteEmsMeterenergyteamdataByIds(ids));
    }
}
