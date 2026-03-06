package com.fportal.web.controller.system;

import com.fportal.common.annotation.Log;
import com.fportal.common.core.controller.BaseController;
import com.fportal.common.core.domain.AjaxResult;
import com.fportal.common.core.page.TableDataInfo;
import com.fportal.common.enums.BusinessType;
import com.fportal.common.utils.poi.ExcelUtil;
import com.fportal.system.domain.EmsEnergyUnit;
import com.fportal.system.domain.Producttypeinfo;
import com.fportal.system.service.IEmsEnergyUnitService;
import com.fportal.system.service.IProducttypeinfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 产品管理Controller
 * 
 * @author chengp
 * @date 2025-06-24
 */
@RestController
@RequestMapping("/ems/producttypeinfo")
public class ProducttypeinfoController extends BaseController
{
    @Autowired
    private IProducttypeinfoService producttypeinfoService;
    /**
     * 查询产品管理列表
     */
    @PreAuthorize("@ss.hasPermi('ems:producttypeinfo:list')")
    @GetMapping("/list")
    public TableDataInfo list(Producttypeinfo producttypeinfo)
    {
        startPage();
        List<Producttypeinfo> list = producttypeinfoService.selectProducttypeinfoList(producttypeinfo);
        return getDataTable(list);
    }
    /**
     * 导出产品管理列表
     */
    @PreAuthorize("@ss.hasPermi('ems:producttypeinfo:export')")
    @Log(title = "产品管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Producttypeinfo producttypeinfo)
    {
        List<Producttypeinfo> list = producttypeinfoService.selectProducttypeinfoList(producttypeinfo);
        ExcelUtil<Producttypeinfo> util = new ExcelUtil<Producttypeinfo>(Producttypeinfo.class);
        util.exportExcel(response, list, "产品管理数据");
    }

    /**
     * 获取产品管理详细信息
     */
    @PreAuthorize("@ss.hasPermi('ems:producttypeinfo:query')")
    @GetMapping(value = "/{producttypeid}")
    public AjaxResult getInfo(@PathVariable("producttypeid") Long producttypeid)
    {
        return success(producttypeinfoService.selectProducttypeinfoByProducttypeid(producttypeid));
    }

    /**
     * 新增产品管理
     */
    @PreAuthorize("@ss.hasPermi('ems:producttypeinfo:add')")
    @Log(title = "产品管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Producttypeinfo producttypeinfo)
    {
        return toAjax(producttypeinfoService.insertProducttypeinfo(producttypeinfo));
    }

    /**
     * 修改产品管理
     */
    @PreAuthorize("@ss.hasPermi('ems:producttypeinfo:edit')")
    @Log(title = "产品管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Producttypeinfo producttypeinfo)
    {
        return toAjax(producttypeinfoService.updateProducttypeinfo(producttypeinfo));
    }

    /**
     * 删除产品管理
     */
    @PreAuthorize("@ss.hasPermi('ems:producttypeinfo:remove')")
    @Log(title = "产品管理", businessType = BusinessType.DELETE)
	@DeleteMapping("/{producttypeids}")
    public AjaxResult remove(@PathVariable Long[] producttypeids)
    {
        return toAjax(producttypeinfoService.deleteProducttypeinfoByProducttypeids(producttypeids));
    }
}
