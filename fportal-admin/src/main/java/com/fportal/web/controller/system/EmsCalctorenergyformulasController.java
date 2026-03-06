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
import com.fportal.system.domain.EmsCalctorenergyformulas;
import com.fportal.system.domain.EmsCalctorenergymetermaps;
import com.fportal.system.domain.EmsMeters;
import com.fportal.system.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 【请填写功能名称】Controller
 * 
 * @author zhouyh
 * @date 2025-06-24
 */
@RestController
@RequestMapping("/ems/calctorenergyformulas")
public class EmsCalctorenergyformulasController extends BaseController
{
    @Autowired
    private IEmsCalctorenergyformulasService emsCalctorenergyformulasService;
    @Autowired
    private IEmsCalctorenergymetermapsService emsCalctorenergymetermapsService;
    @Autowired
    private IEmsMetersService emsMetersService;
    @Autowired
    private ISysDeptService deptService;
    @Autowired
    private ISysRoleService roleService;

    /**
     * 查询【请填写功能名称】列表
     */
    @PreAuthorize("@ss.hasPermi('ems:calctorenergyformulas:list')")
    @GetMapping("/list")
    public TableDataInfo list(EmsCalctorenergyformulas emsCalctorenergyformulas)
    {
        startPage();
        List<EmsCalctorenergyformulas> list = emsCalctorenergyformulasService.selectEmsCalctorenergyformulasList(emsCalctorenergyformulas);
        return getDataTable(list);
    }

    /**
     * 导出【请填写功能名称】列表
     */
    @PreAuthorize("@ss.hasPermi('ems:calctorenergyformulas:export')")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, EmsCalctorenergyformulas emsCalctorenergyformulas)
    {
        List<EmsCalctorenergyformulas> list = emsCalctorenergyformulasService.selectEmsCalctorenergyformulasList(emsCalctorenergyformulas);
        ExcelUtil<EmsCalctorenergyformulas> util = new ExcelUtil<EmsCalctorenergyformulas>(EmsCalctorenergyformulas.class);
        util.exportExcel(response, list, "【请填写功能名称】数据");
    }

    /**
     * 获取【请填写功能名称】详细信息
     */
    @PreAuthorize("@ss.hasPermi('ems:calctorenergyformulas:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(emsCalctorenergyformulasService.selectEmsCalctorenergyformulasById(id));
    }

    /**
     * 新增【请填写功能名称】
     */
    @PreAuthorize("@ss.hasPermi('ems:calctorenergyformulas:add')")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody EmsCalctorenergyformulas emsCalctorenergyformulas)
    {
        return toAjax(emsCalctorenergyformulasService.insertEmsCalctorenergyformulas(emsCalctorenergyformulas));
    }

    /**
     * 修改【请填写功能名称】
     */
    @PreAuthorize("@ss.hasPermi('ems:calctorenergyformulas:edit')")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody EmsCalctorenergyformulas emsCalctorenergyformulas)
    {
        return toAjax(emsCalctorenergyformulasService.updateEmsCalctorenergyformulas(emsCalctorenergyformulas));
    }

    /**
     * 删除【请填写功能名称】
     */
    @PreAuthorize("@ss.hasPermi('ems:calctorenergyformulas:remove')")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(emsCalctorenergyformulasService.deleteEmsCalctorenergyformulasByIds(ids));
    }


//--------------公式-----------------

    /**
     * 查询节点计量公式配置列表
     */
    @PreAuthorize("@ss.hasPermi('ems:calctorenergyformulas:maplist')")
    @GetMapping("/maplist")
    public TableDataInfo maplist(EmsCalctorenergymetermaps emsCalctorenergymetermaps)
    {
        startPage();
        List<EmsCalctorenergymetermaps> list = emsCalctorenergymetermapsService.selectEmsCalctorenergymetermapsList(emsCalctorenergymetermaps);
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
     * 导出节点计量公式配置列表
     */
    @PreAuthorize("@ss.hasPermi('ems:calctorenergyformulas:mapexport')")
    @Log(title = "节点计量公式配置", businessType = BusinessType.EXPORT)
    @PostMapping("/mapexport")
    public void mapexport(HttpServletResponse response, EmsCalctorenergymetermaps emsCalctorenergymetermaps)
    {
        List<EmsCalctorenergymetermaps> list = emsCalctorenergymetermapsService.selectEmsCalctorenergymetermapsList(emsCalctorenergymetermaps);
        ExcelUtil<EmsCalctorenergymetermaps> util = new ExcelUtil<EmsCalctorenergymetermaps>(EmsCalctorenergymetermaps.class);
        util.exportExcel(response, list, "节点计量公式配置数据");
    }

    /**
     * 获取节点计量公式配置详细信息
     */
    @PreAuthorize("@ss.hasPermi('ems:calctorenergyformulas:mapquery')")
    @GetMapping(value = "/mapquery/{id}")
    public AjaxResult getmapInfo(@PathVariable("id") Long id)
    {
        return success(emsCalctorenergymetermapsService.selectEmsCalctorenergymetermapsById(id));
    }

    /**
     * 新增节点计量公式配置
     */
    @PreAuthorize("@ss.hasPermi('ems:calctorenergyformulas:addmap')")
    @Log(title = "节点计量公式配置", businessType = BusinessType.INSERT)
    @PostMapping("/addmap")
    public AjaxResult addmap(@RequestBody EmsCalctorenergymetermaps emsCalctorenergymetermaps)
    {
        return toAjax(emsCalctorenergymetermapsService.insertEmsCalctorenergymetermaps(emsCalctorenergymetermaps));
    }

    /**
     * 修改节点计量公式配置
     */
    @PreAuthorize("@ss.hasPermi('ems:calctorenergyformulas:editmap')")
    @Log(title = "节点计量公式配置", businessType = BusinessType.UPDATE)
    @PutMapping("/editmap")
    public AjaxResult editmap(@RequestBody EmsCalctorenergymetermaps emsCalctorenergymetermaps)
    {
        return toAjax(emsCalctorenergymetermapsService.updateEmsCalctorenergymetermaps(emsCalctorenergymetermaps));
    }

    /**
     * 删除节点计量公式配置
     */
    @PreAuthorize("@ss.hasPermi('ems:calctorenergyformulas:removemap')")
    @Log(title = "节点计量公式配置", businessType = BusinessType.DELETE)
    @DeleteMapping("/mapremove/{ids}")
    public AjaxResult mapremove(@PathVariable Long[] ids)
    {
        return toAjax(emsCalctorenergymetermapsService.deleteEmsCalctorenergymetermapsByIds(ids));
    }


    ////获取能耗计量单位下拉
    @PreAuthorize("@ss.hasPermi('ems:calctorenergyformulas:list')")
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
    @PreAuthorize("@ss.hasPermi('ems:calctorenergyformulas:list')")
    @GetMapping("/orgTree")
    public AjaxResult orgTree(SysDept dept) {
        return success(deptService.selectDeptTreeList(dept));
    }
}
