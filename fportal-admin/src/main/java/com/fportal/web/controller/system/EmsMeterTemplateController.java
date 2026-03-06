package com.fportal.web.controller.system;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.fportal.common.utils.SelectArrayItem;
import com.fportal.common.utils.SelectUtils;
import com.fportal.system.domain.EmsMeterTemplateParam;
import com.fportal.system.domain.SysNodeType;
import com.fportal.system.service.IEmsMeterTemplateParamService;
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
import com.fportal.system.domain.EmsMeterTemplate;
import com.fportal.system.service.IEmsMeterTemplateService;
import com.fportal.common.utils.poi.ExcelUtil;
import com.fportal.common.core.page.TableDataInfo;

/**
 * 计量模板管理Controller
 * 
 * @author zhouyh
 * @date 2025-07-07
 */
@RestController
@RequestMapping("/ems/metertemplate")
public class EmsMeterTemplateController extends BaseController
{
    @Autowired
    private IEmsMeterTemplateService emsMeterTemplateService;
    @Autowired
    private IEmsMeterTemplateParamService emsMeterTemplateParamService;
    /**
     * 查询计量模板管理列表
     */
    @PreAuthorize("@ss.hasPermi('ems:metertemplate:list')")
    @GetMapping("/list")
    public TableDataInfo list(EmsMeterTemplate emsMeterTemplate)
    {
        startPage();
        List<EmsMeterTemplate> list = emsMeterTemplateService.selectEmsMeterTemplateList(emsMeterTemplate);
        return getDataTable(list);
    }

    /**
     * 导出计量模板管理列表
     */
    @PreAuthorize("@ss.hasPermi('ems:metertemplate:export')")
    @Log(title = "计量模板管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, EmsMeterTemplate emsMeterTemplate)
    {
        List<EmsMeterTemplate> list = emsMeterTemplateService.selectEmsMeterTemplateList(emsMeterTemplate);
        ExcelUtil<EmsMeterTemplate> util = new ExcelUtil<EmsMeterTemplate>(EmsMeterTemplate.class);
        util.exportExcel(response, list, "计量模板管理数据");
    }

    /**
     * 获取计量模板管理详细信息
     */
    @PreAuthorize("@ss.hasPermi('ems:metertemplate:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(emsMeterTemplateService.selectEmsMeterTemplateById(id));
    }

    /**
     * 新增计量模板管理
     */
    @PreAuthorize("@ss.hasPermi('ems:metertemplate:add')")
    @Log(title = "计量模板管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody EmsMeterTemplate emsMeterTemplate)
    {
        return toAjax(emsMeterTemplateService.insertEmsMeterTemplate(emsMeterTemplate));
    }

    /**
     * 修改计量模板管理
     */
    @PreAuthorize("@ss.hasPermi('ems:metertemplate:edit')")
    @Log(title = "计量模板管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody EmsMeterTemplate emsMeterTemplate)
    {
        return toAjax(emsMeterTemplateService.updateEmsMeterTemplate(emsMeterTemplate));
    }

    /**
     * 删除计量模板管理
     */
    @PreAuthorize("@ss.hasPermi('ems:metertemplate:remove')")
    @Log(title = "计量模板管理", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(emsMeterTemplateService.deleteEmsMeterTemplateByIds(ids));
    }
    //计量模板参数
    ////获取计量模版下拉
    @PreAuthorize("@ss.hasPermi('ems:metertemlate:paramlist')")
    @GetMapping("/metertemplateselect")
    public AjaxResult getMeterTemplateSelect(){
        AjaxResult ajax = AjaxResult.success();
        EmsMeterTemplate emsMeterTemplate=new EmsMeterTemplate();
        //emsMeterTemplate.setUseState(1l);
        List<EmsMeterTemplate> list=emsMeterTemplateService.selectEmsMeterTemplateList(emsMeterTemplate);
        List<SelectArrayItem> rl= SelectUtils.ConvertSelectArray(list,"id","templateName");
        ajax.put(AjaxResult.DATA_TAG,rl);
        return ajax;
    }
    /**
     * 查询计量模板参数列表
     */
    @PreAuthorize("@ss.hasPermi('ems:metertemlate:paramlist')")
    @GetMapping("/paramlist")
    public TableDataInfo listParam(EmsMeterTemplateParam emsMeterTemplateParam)
    {
        startPage();
        List<EmsMeterTemplateParam> list = emsMeterTemplateParamService.selectEmsMeterTemplateParamList(emsMeterTemplateParam);
        return getDataTable(list);
    }

    /**
     * 导出计量模板参数列表
     */
    @PreAuthorize("@ss.hasPermi('ems:metertemlate:paramexport')")
    @Log(title = "计量模板参数", businessType = BusinessType.EXPORT)
    @PostMapping("/paramexport")
    public void exportParam(HttpServletResponse response, EmsMeterTemplateParam emsMeterTemplateParam)
    {
        List<EmsMeterTemplateParam> list = emsMeterTemplateParamService.selectEmsMeterTemplateParamList(emsMeterTemplateParam);
        ExcelUtil<EmsMeterTemplateParam> util = new ExcelUtil<EmsMeterTemplateParam>(EmsMeterTemplateParam.class);
        util.exportExcel(response, list, "计量模板参数数据");
    }

    /**
     * 获取计量模板参数详细信息
     */
    @PreAuthorize("@ss.hasPermi('ems:metertemlate:paramquery')")
    @GetMapping(value = "paramquery/{id}")
    public AjaxResult getParamInfo(@PathVariable("id") Long id)
    {
        return success(emsMeterTemplateParamService.selectEmsMeterTemplateParamById(id));
    }

    /**
     * 新增计量模板参数
     */
    @PreAuthorize("@ss.hasPermi('ems:metertemlate:paramadd')")
    @Log(title = "计量模板参数", businessType = BusinessType.INSERT)
    @PostMapping(value = "paramadd")
    public AjaxResult paramAdd(@RequestBody EmsMeterTemplateParam emsMeterTemplateParam)
    {
        return toAjax(emsMeterTemplateParamService.insertEmsMeterTemplateParam(emsMeterTemplateParam));
    }

    /**
     * 修改计量模板参数
     */
    @PreAuthorize("@ss.hasPermi('ems:metertemlate:paramedit')")
    @Log(title = "计量模板参数", businessType = BusinessType.UPDATE)
    @PutMapping(value = "paramedit")
    public AjaxResult editParam(@RequestBody EmsMeterTemplateParam emsMeterTemplateParam)
    {
        return toAjax(emsMeterTemplateParamService.updateEmsMeterTemplateParam(emsMeterTemplateParam));
    }

    /**
     * 删除计量模板参数
     */
    @PreAuthorize("@ss.hasPermi('ems:metertemlate:paramremove')")
    @Log(title = "计量模板参数", businessType = BusinessType.DELETE)
    @DeleteMapping("paramremove/{ids}")
    public AjaxResult removeParam(@PathVariable Long[] ids)
    {
        return toAjax(emsMeterTemplateParamService.deleteEmsMeterTemplateParamByIds(ids));
    }

}
