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
 * 计量表日能耗Controller
 * 
 * @author chengp
 * @date 2025-06-24
 */
@RestController
@RequestMapping("/ems/meterenergydaydata")
public class EmsMeterenergydaydataController extends BaseController
{
    @Autowired
    private IEmsMeterenergydaydataService emsMeterenergydaydataService;
    /**
     * 查询计量表日能耗列表
     */
    @PreAuthorize("@ss.hasPermi('ems:meterenergydaydata:list')")
    @GetMapping("/list")
    public TableDataInfo list(EmsMeterenergydaydata emsMeterenergydaydata)
    {
        startPage();
        List<EmsMeterenergydaydata> list = emsMeterenergydaydataService.selectEmsMeterenergydaydataList(emsMeterenergydaydata);
        return getDataTable(list);
    }

    /**
     * 导出计量表日能耗列表
     */
    @PreAuthorize("@ss.hasPermi('ems:meterenergydaydata:export')")
    @Log(title = "计量表日能耗", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, EmsMeterenergydaydata emsMeterenergydaydata)
    {
        List<EmsMeterenergydaydata> list = emsMeterenergydaydataService.selectEmsMeterenergydaydataList(emsMeterenergydaydata);
        ExcelUtil<EmsMeterenergydaydata> util = new ExcelUtil<EmsMeterenergydaydata>(EmsMeterenergydaydata.class);
        util.exportExcel(response, list, "计量表日能耗数据");
    }
    @Autowired
    private BusiTimeUtils busiTimeUtils;
    @PreAuthorize("@ss.hasPermi('ems:meterenergydaydata:getDate')")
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
    /**
     * 获取计量表日能耗详细信息
     */
    @PreAuthorize("@ss.hasPermi('ems:meterenergydaydata:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(emsMeterenergydaydataService.selectEmsMeterenergydaydataById(id));
    }

    /**
     * 新增计量表日能耗
     */
    @PreAuthorize("@ss.hasPermi('ems:meterenergydaydata:add')")
    @Log(title = "计量表日能耗", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody EmsMeterenergydaydata emsMeterenergydaydata)
    {
        LoginUser loginUser = SecurityUtils.getLoginUser();
        SysUser user = loginUser.getUser();
        emsMeterenergydaydata.setModifyuserame(user.getNickName());
        emsMeterenergydaydata.setModifytime(new Date());
        return toAjax(emsMeterenergydaydataService.insertEmsMeterenergydaydata(emsMeterenergydaydata));
    }

    /**
     * 修改计量表日能耗
     */
    @PreAuthorize("@ss.hasPermi('ems:meterenergydaydata:edit')")
    @Log(title = "计量表日能耗", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody EmsMeterenergydaydata emsMeterenergydaydata)
    {
        LoginUser loginUser = SecurityUtils.getLoginUser();
        SysUser user = loginUser.getUser();
        emsMeterenergydaydata.setModifyuserame(user.getNickName());
        emsMeterenergydaydata.setModifytime(new Date());
        return toAjax(emsMeterenergydaydataService.updateEmsMeterenergydaydata(emsMeterenergydaydata));
    }

    /**
     * 删除计量表日能耗
     */
    @PreAuthorize("@ss.hasPermi('ems:meterenergydaydata:remove')")
    @Log(title = "计量表日能耗", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(emsMeterenergydaydataService.deleteEmsMeterenergydaydataByIds(ids));
    }
}
