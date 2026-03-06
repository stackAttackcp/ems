package com.fportal.web.controller.system;

import com.fportal.common.annotation.Log;
import com.fportal.common.core.controller.BaseController;
import com.fportal.common.core.domain.AjaxResult;
import com.fportal.common.core.domain.entity.SysDept;
import com.fportal.common.core.domain.entity.SysRole;
import com.fportal.common.core.domain.entity.SysUser;
import com.fportal.common.core.domain.model.LoginUser;
import com.fportal.common.core.page.TableDataInfo;
import com.fportal.common.enums.BusinessType;
import com.fportal.common.utils.poi.ExcelUtil;
import com.fportal.system.domain.EmsCalctorenergyformuladayhistory;
import com.fportal.system.domain.EmsFormulamapsdayhistory;
import com.fportal.system.domain.EmsMeters;
import com.fportal.system.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 节点用能结构日历史记录Controller
 * 
 * @author wanjc
 * @date 2025-06-27
 */
@RestController
@RequestMapping("/ems/calctorenergyformuladayhistory")
public class EmsCalctorenergyformuladayhistoryController extends BaseController
{
    @Autowired
    private IEmsCalctorenergyformuladayhistoryService emsCalctorenergyformuladayhistoryService;

    @Autowired
    private IEmsMetersService emsMetersService;

    @Autowired
    private IEmsFormulamapsdayhistoryService emsFormulamapsdayhistoryService;

    @Autowired
    private ISysDeptService deptService;
    @Autowired
    private ISysRoleService roleService;

    /**
     * 查询节点用能结构日历史记录列表
     */
    @PreAuthorize("@ss.hasPermi('ems:calctorenergyformuladayhistory:list')")
    @GetMapping("/list")
    public TableDataInfo list(EmsCalctorenergyformuladayhistory emsCalctorenergyformuladayhistory)
    {
        startPage();
        List<EmsCalctorenergyformuladayhistory> list = emsCalctorenergyformuladayhistoryService.selectEmsCalctorenergyformuladayhistoryList(emsCalctorenergyformuladayhistory);
        return getDataTable(list);
    }

    /**
     * 导出节点用能结构日历史记录列表
     */
    @PreAuthorize("@ss.hasPermi('ems:calctorenergyformuladayhistory:export')")
    @Log(title = "节点用能结构日历史记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, EmsCalctorenergyformuladayhistory emsCalctorenergyformuladayhistory)
    {
        List<EmsCalctorenergyformuladayhistory> list = emsCalctorenergyformuladayhistoryService.selectEmsCalctorenergyformuladayhistoryList(emsCalctorenergyformuladayhistory);
        ExcelUtil<EmsCalctorenergyformuladayhistory> util = new ExcelUtil<EmsCalctorenergyformuladayhistory>(EmsCalctorenergyformuladayhistory.class);
        util.exportExcel(response, list, "节点用能结构日历史记录数据");
    }

    /**
     * 获取节点用能结构日历史记录详细信息
     */
    @PreAuthorize("@ss.hasPermi('ems:calctorenergyformuladayhistory:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(emsCalctorenergyformuladayhistoryService.selectEmsCalctorenergyformuladayhistoryById(id));
    }

    /**
     * 新增节点用能结构日历史记录
     */
    @PreAuthorize("@ss.hasPermi('ems:calctorenergyformuladayhistory:add')")
    @Log(title = "节点用能结构日历史记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody EmsCalctorenergyformuladayhistory emsCalctorenergyformuladayhistory)
    {
        return toAjax(emsCalctorenergyformuladayhistoryService.insertEmsCalctorenergyformuladayhistory(emsCalctorenergyformuladayhistory));
    }

    /**
     * 修改节点用能结构日历史记录
     */
    @PreAuthorize("@ss.hasPermi('ems:calctorenergyformuladayhistory:edit')")
    @Log(title = "节点用能结构日历史记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody EmsCalctorenergyformuladayhistory emsCalctorenergyformuladayhistory)
    {
        return toAjax(emsCalctorenergyformuladayhistoryService.updateEmsCalctorenergyformuladayhistory(emsCalctorenergyformuladayhistory));
    }

    /**
     * 删除节点用能结构日历史记录
     */
    @PreAuthorize("@ss.hasPermi('ems:calctorenergyformuladayhistory:remove')")
    @Log(title = "节点用能结构日历史记录", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(emsCalctorenergyformuladayhistoryService.deleteEmsCalctorenergyformuladayhistoryByIds(ids));
    }



    /**
     * 查询节点计量日历史公式配置列表
     */
    @PreAuthorize("@ss.hasPermi('ems:calctorenergyformuladayhistory:maplist')")
    @GetMapping("/maplist")
    public TableDataInfo maplist(EmsFormulamapsdayhistory emsFormulamapsdayhistory)
    {
        startPage();
        List<EmsFormulamapsdayhistory> list = emsFormulamapsdayhistoryService.selectEmsFormulamapsdayhistoryList(emsFormulamapsdayhistory);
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
     * 导出节点计量日历史公式配置列表
     */
    @PreAuthorize("@ss.hasPermi('ems:calctorenergyformuladayhistory:mapexport')")
    @Log(title = "节点计量日历史公式配置", businessType = BusinessType.EXPORT)
    @PostMapping("/mapexport")
    public void mapexport(HttpServletResponse response, EmsFormulamapsdayhistory emsFormulamapsdayhistory)
    {
        List<EmsFormulamapsdayhistory> list = emsFormulamapsdayhistoryService.selectEmsFormulamapsdayhistoryList(emsFormulamapsdayhistory);
        ExcelUtil<EmsFormulamapsdayhistory> util = new ExcelUtil<EmsFormulamapsdayhistory>(EmsFormulamapsdayhistory.class);
        util.exportExcel(response, list, "节点计量日历史公式配置数据");
    }

    /**
     * 获取节点计量日历史公式配置详细信息
     */
    @PreAuthorize("@ss.hasPermi('ems:calctorenergyformuladayhistory:mapquery')")
    @GetMapping(value = "/mapquery/{id}")
    public AjaxResult mapgetInfo(@PathVariable("id") Long id)
    {
        return success(emsFormulamapsdayhistoryService.selectEmsFormulamapsdayhistoryById(id));
    }

    /**
     * 新增节点计量日历史公式配置
     */
    @PreAuthorize("@ss.hasPermi('ems:calctorenergyformuladayhistory:addmap')")
    @Log(title = "节点计量日历史公式配置", businessType = BusinessType.INSERT)
    @PostMapping("/addmap")
    public AjaxResult addmap(@RequestBody EmsFormulamapsdayhistory emsFormulamapsdayhistory)
    {
        return toAjax(emsFormulamapsdayhistoryService.insertEmsFormulamapsdayhistory(emsFormulamapsdayhistory));
    }

    /**
     * 修改节点计量日历史公式配置
     */
    @PreAuthorize("@ss.hasPermi('ems:calctorenergyformuladayhistory:editmap')")
    @Log(title = "节点计量日历史公式配置", businessType = BusinessType.UPDATE)
    @PutMapping("/editmap")
    public AjaxResult editmap(@RequestBody EmsFormulamapsdayhistory emsFormulamapsdayhistory)
    {
        return toAjax(emsFormulamapsdayhistoryService.updateEmsFormulamapsdayhistory(emsFormulamapsdayhistory));
    }

    /**
     * 删除节点计量日历史公式配置
     */
    @PreAuthorize("@ss.hasPermi('ems:calctorenergyformuladayhistory:removemap')")
    @Log(title = "节点计量日历史公式配置", businessType = BusinessType.DELETE)
    @DeleteMapping("/mapremove/{ids}")
    public AjaxResult mapremove(@PathVariable Long[] ids)
    {
        return toAjax(emsFormulamapsdayhistoryService.deleteEmsFormulamapsdayhistoryByIds(ids));
    }

    ////获取能耗计量单位下拉
    @PreAuthorize("@ss.hasPermi('ems:calctorenergyformuladayhistory:list')")
    @GetMapping("/energymeterselect")
    public AjaxResult getEnergyUseMeterSelect() {
        AjaxResult ajax = AjaxResult.success();
        EmsMeters emsMeters = new EmsMeters();
        emsMeters.setMeterstate(1L);
        List<EmsMeters> list = emsMetersService.selectEmsMetersList(emsMeters);
        ajax.put(AjaxResult.DATA_TAG, list);
        return ajax;
    }

    /**
     * 获取【组织机构树列表】列表
     */
    @PreAuthorize("@ss.hasPermi('ems:calctorenergyformuladayhistory:list')")
    @GetMapping("/orgTree")
    public AjaxResult orgTree(SysDept dept) {
        return success(deptService.selectDeptTreeList(dept));
    }
}
