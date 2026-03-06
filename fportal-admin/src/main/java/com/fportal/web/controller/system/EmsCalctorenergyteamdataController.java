package com.fportal.web.controller.system;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;
import javax.servlet.http.HttpServletResponse;

import com.fportal.common.core.domain.entity.SysDept;
import com.fportal.common.core.domain.entity.SysRole;
import com.fportal.common.core.domain.entity.SysUser;
import com.fportal.common.core.domain.model.LoginUser;
import com.fportal.common.utils.SecurityUtils;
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
 * 统计节点班能耗Controller
 * 
 * @author chengp
 * @date 2025-07-07
 */
@RestController
@RequestMapping("/ems/calctorenergyteamdata")
public class EmsCalctorenergyteamdataController extends BaseController
{
    @Autowired
    private IEmsCalctorenergyteamdataService emsCalctorenergyteamdataService;
    @Autowired
    private ISysDeptService deptService;
    @Autowired
    private ISysRoleService roleService;
    /**
     * 查询统计节点班能耗列表
     */
    @PreAuthorize("@ss.hasPermi('ems:calctorenergyteamdata:list')")
    @GetMapping("/list")
    public TableDataInfo list(EmsCalctorenergyteamdata emsCalctorenergyteamdata)
    {
        startPage();
        List<EmsCalctorenergyteamdata> list = emsCalctorenergyteamdataService.selectEmsCalctorenergyteamdataList(emsCalctorenergyteamdata);
        return getDataTable(list);
    }
    //节点详情 查询节点下的计量表
    @PreAuthorize("@ss.hasPermi('ems:calctorenergyteamdata:edit')")
    @GetMapping("/meterlist")
    public TableDataInfo meterlist(Integer calctorid,String reportday,Integer shift,Integer termNo,Integer energyid,Integer energyusetypeid)
    {
        startPage();
        List<VEmsCalctorenergymetermaps> list = emsCalctorenergyteamdataService.selectEmsMeterenergyteamdataList(calctorid,reportday,shift,termNo,energyid,energyusetypeid);
        LoginUser loginUser = super.getLoginUser();
        // SysUser user = userService.selectUserById(loginUser.getUserId());
        List<SysRole> roles = roleService.selectRolesByUserId(loginUser.getUserId());//根据用户获取角色
        List<SysRole> roleList;
        if(SysUser.isAdmin(loginUser.getUserId())){
            roleList = roles;
        }else{
            roleList = roles.stream().filter(r -> !r.isAdmin()).collect(Collectors.toList());
        }
        for(SysRole role:roleList) {
            List<Long> meterids = deptService.selectMeterListByRoleId(role.getRoleId());
            for (int i = 0; i < list.size(); i++) {
                Long meterid=list.get(i).getMeterid();
                if(!meterids.contains(meterid)){
                    list.get(i).setHasRole(false);
                }
            }
        }
        return getDataTable(list);
    }
    /**
     * 导出统计节点班能耗列表
     */
    @PreAuthorize("@ss.hasPermi('ems:calctorenergyteamdata:export')")
    @Log(title = "统计节点班能耗", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, EmsCalctorenergyteamdata emsCalctorenergyteamdata)
    {
        List<EmsCalctorenergyteamdata> list = emsCalctorenergyteamdataService.selectEmsCalctorenergyteamdataList(emsCalctorenergyteamdata);
        ExcelUtil<EmsCalctorenergyteamdata> util = new ExcelUtil<EmsCalctorenergyteamdata>(EmsCalctorenergyteamdata.class);
        util.exportExcel(response, list, "统计节点班能耗数据");
    }

    /**
     * 获取统计节点班能耗详细信息
     */
    @PreAuthorize("@ss.hasPermi('ems:calctorenergyteamdata:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(emsCalctorenergyteamdataService.selectEmsCalctorenergyteamdataById(id));
    }

    /**
     * 新增统计节点班能耗
     */
    @PreAuthorize("@ss.hasPermi('ems:calctorenergyteamdata:add')")
    @Log(title = "统计节点班能耗", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody EmsCalctorenergyteamdata emsCalctorenergyteamdata)
    {
        return toAjax(emsCalctorenergyteamdataService.insertEmsCalctorenergyteamdata(emsCalctorenergyteamdata));
    }

    /**
     * 修改统计节点班能耗
     */
    @PreAuthorize("@ss.hasPermi('ems:calctorenergyteamdata:edit')")
    @Log(title = "统计节点班能耗", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody EmsCalctorenergyteamdata emsCalctorenergyteamdata)
    {
        LoginUser loginUser = SecurityUtils.getLoginUser();
        SysUser user = loginUser.getUser();
        emsCalctorenergyteamdata.setModifyuserame(user.getNickName());
        emsCalctorenergyteamdata.setModifytime(new Date());
        return toAjax(emsCalctorenergyteamdataService.updateEmsCalctorenergyteamdata(emsCalctorenergyteamdata));
    }

    /**
     * 删除统计节点班能耗
     */
    @PreAuthorize("@ss.hasPermi('ems:calctorenergyteamdata:remove')")
    @Log(title = "统计节点班能耗", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(emsCalctorenergyteamdataService.deleteEmsCalctorenergyteamdataByIds(ids));
    }
}
