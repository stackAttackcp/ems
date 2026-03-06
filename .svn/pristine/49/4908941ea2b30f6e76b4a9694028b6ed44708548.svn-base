package com.fportal.web.controller.system;

import com.fportal.common.core.controller.BaseController;
import com.fportal.common.core.domain.AjaxResult;
import com.fportal.common.core.domain.entity.SysDept;
import com.fportal.common.core.page.TableDataInfo;
import com.fportal.common.utils.SelectArrayItem;
import com.fportal.common.utils.SelectUtils;
import com.fportal.system.domain.EmsEnergymonthquotadata;
import com.fportal.system.domain.EmsEnergy;
import com.fportal.system.domain.EmsEnergyUsetype;
import com.fportal.system.service.IEmsEnergymonthquotadataService;
import com.fportal.system.service.IEmsEnergyService;
import com.fportal.system.service.IEmsEnergyUsetypeService;
import com.fportal.system.service.ISysDeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @author zhouyh
 * @date 2025/7/9 15:07
 * @description: 节点月能耗趋势
 */
@RestController
@RequestMapping("/ems/energyPerformanceAppraisal")
public class EnergyPerformanceAppraisalController extends BaseController{

    @Autowired
    private IEmsEnergymonthquotadataService emsEnergymonthquotadataService;
    /**
     * 查询节点月能耗趋势列表
     */
    @PreAuthorize("@ss.hasPermi('ems:energyPerformanceAppraisal:list')")
    @GetMapping("/list")
    public TableDataInfo list(EmsEnergymonthquotadata emsEnergymonthquotadata)
    {
        startPage();

        List<EmsEnergymonthquotadata> list = emsEnergymonthquotadataService.selectEmsEnergymonthquotadataList(emsEnergymonthquotadata);
        return getDataTable(list);
    }
    @PreAuthorize("@ss.hasPermi('ems:energyPerformanceAppraisal:list')")
    @GetMapping("/listall")
    public TableDataInfo listAll(EmsEnergymonthquotadata emsEnergymonthquotadata)
    {
        List<EmsEnergymonthquotadata> list = emsEnergymonthquotadataService.selectEmsEnergymonthquotadataList(emsEnergymonthquotadata);
        return getDataTable(list);
    }
}
