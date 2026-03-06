package com.fportal.web.controller.system;

import com.fportal.common.annotation.Log;
import com.fportal.common.config.FPortalConfig;
import com.fportal.common.core.controller.BaseController;
import com.fportal.common.core.domain.AjaxResult;
import com.fportal.common.core.domain.entity.SysDept;
import com.fportal.common.core.page.TableDataInfo;
import com.fportal.common.enums.BusinessType;
import com.fportal.common.utils.BillBusiCodeUtils;
import com.fportal.common.utils.SelectArrayItem;
import com.fportal.common.utils.SelectUtils;
import com.fportal.common.utils.TimeUnits;
import com.fportal.common.utils.poi.ExcelUtil;
import com.fportal.framework.config.InfluxDbConfig;
import com.fportal.system.domain.*;
import com.fportal.system.service.*;
import com.influxdb.client.InfluxDBClient;
import com.influxdb.client.InfluxDBClientFactory;
import com.influxdb.query.FluxRecord;
import com.influxdb.query.FluxTable;
import net.sf.jsqlparser.expression.DateTimeLiteralExpression;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.text.ParseException;
import java.util.*;

/**
 * 验证单Controller
 *
 * @author zhouyh
 * @date 2025-04-30
 */
@RestController
@RequestMapping("/laboratory/checkbill")
public class LabCheckBillController extends BaseController {
    @Autowired
    private ILabCheckBillService labCheckBillService;//验证单
    @Autowired
    private ISysDeptService deptService;
    @Autowired
    private ISysBillBusiTypeService sysBillBusiTypeService;
    @Autowired
    private IEmsEnergyUnitService emsEnergyUnitService;
    @Autowired
    private ILabCheckBillThingService labCheckBillThingService;//验证单物料
    @Autowired
    private ILabCheckBillMeterService labCheckBillMeterService;//验证单仪表
    @Autowired
    private ISysNodeTypeService sysNodeTypeService;//仪表类型
    @Autowired
    private IEmsEnergyService emsEnergyService;//基础能源
    @Autowired
    private ILabCheckBillDeviceService labCheckBillDeviceService;//验证单设备
    @Autowired
    private IEmsMetersService emsMetersService;//仪表
    @Autowired
    private ILabCheckBillTestService labCheckBillTestService;//验证单检化验数据
    @Autowired
    private ILabCheckBillEnergyService labCheckBillEnergyService;//验证单能耗
    @Autowired
    private IEmsMeterparamsService emsMeterparamsService;
    @Autowired
    private IEmsNodeparamsService emsNodeparamsService;

    @Value("${influxdb.url}")
    private String url;
    @Value("${influxdb.token}")
    private String token;
    @Value("${influxdb.org}")
    private String org;
    @Value("${influxdb.bucket}")
    private String bucket;

    /**
     * 查询验证单列表
     */
    @PreAuthorize("@ss.hasPermi('laboratory:checkbill:list')")
    @GetMapping("/list")
    public TableDataInfo list(LabCheckBill labCheckBill) {
        InfluxDbConfig influxDbConfig = new InfluxDbConfig();
        influxDbConfig.test();

        FPortalConfig fportalConfig = new FPortalConfig();
        fportalConfig.getCopyrightYear();

        //  influxdbTwoService.test();
        //预处理,开始和结束时间范围
        if (labCheckBill.getSatrtTimeRange() != null && !labCheckBill.getSatrtTimeRange().isEmpty()) {
            String[] srs = labCheckBill.getSatrtTimeRange().split(",");
            labCheckBill.setSatrtTimeRangeStart(srs[0]);
            labCheckBill.setSatrtTimeRangeEnd(srs[1]);
        }
        if (labCheckBill.getEndTimeRange() != null && !labCheckBill.getEndTimeRange().isEmpty()) {
            String[] srs = labCheckBill.getEndTimeRange().split(",");
            labCheckBill.setEndTimeRangeStart(srs[0]);
            labCheckBill.setEndTimeRangeEnd(srs[1]);
        }

        startPage();
        List<LabCheckBill> list = labCheckBillService.selectLabCheckBillList(labCheckBill);
        return getDataTable(list);
    }

    ////获取业务小类下拉
    @PreAuthorize("@ss.hasPermi('laboratory:checkbill:list')")
    @GetMapping("/billbusitypeselect")
    public AjaxResult getSysBillBusiTypeSelect(Long busiClassId) {
        AjaxResult ajax = AjaxResult.success();
        SysBillBusiType sysBillBusiType = new SysBillBusiType();
        sysBillBusiType.setBusiClassId(busiClassId);
        sysBillBusiType.setInUse(1);
        List<SysBillBusiType> list = sysBillBusiTypeService.selectSysBillBusiTypeList(sysBillBusiType);
        List<SelectArrayItem> rl = SelectUtils.ConvertSelectArray(list, "id", "busiType");
        ajax.put(AjaxResult.DATA_TAG, rl);
        return ajax;
    }

    /**
     * 导出验证单列表
     */
    @PreAuthorize("@ss.hasPermi('laboratory:checkbill:export')")
    @Log(title = "验证单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, LabCheckBill labCheckBill) {
        List<LabCheckBill> list = labCheckBillService.selectLabCheckBillList(labCheckBill);
        ExcelUtil<LabCheckBill> util = new ExcelUtil<LabCheckBill>(LabCheckBill.class);
        util.exportExcel(response, list, "验证单数据");
    }

    /**
     * 获取验证单详细信息
     */
    @PreAuthorize("@ss.hasPermi('laboratory:checkbill:query')")
    @GetMapping(value = "/{billId}")
    public AjaxResult getInfo(@PathVariable("billId") Long billId) {
        return success(labCheckBillService.selectLabCheckBillByBillId(billId));
    }

    /**
     * 新增验证单
     */
    @PreAuthorize("@ss.hasPermi('laboratory:checkbill:add')")
    @Log(title = "验证单", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody LabCheckBill labCheckBill) {
        //预处理，生成唯一的流水单号
        //BillBusiCodeUtils.getBillBusiCode("","");
        if (labCheckBill.getBusiTypeId() != null) {
            SysBillBusiType sysBillBusiType = sysBillBusiTypeService.selectSysBillBusiTypeById(labCheckBill.getBusiTypeId());
            if (sysBillBusiType != null) {
                String code = BillBusiCodeUtils.getBillBusiCode(sysBillBusiType.getBusiCode(), sysBillBusiType.getTypeCode());
                labCheckBill.setBusiNo(code);
            }
        }

        return toAjax(labCheckBillService.insertLabCheckBill(labCheckBill));
    }

    /**
     * 修改验证单
     */
    @PreAuthorize("@ss.hasPermi('laboratory:checkbill:edit')")
    @Log(title = "验证单", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody LabCheckBill labCheckBill) {
        return toAjax(labCheckBillService.updateLabCheckBill(labCheckBill));
    }

    /**
     * 删除验证单
     */
    @PreAuthorize("@ss.hasPermi('laboratory:checkbill:remove')")
    @Log(title = "验证单", businessType = BusinessType.DELETE)
    @DeleteMapping("/{billIds}")
    public AjaxResult remove(@PathVariable Long[] billIds) {
        return toAjax(labCheckBillService.deleteLabCheckBillByBillIds(billIds));
    }

    /**
     * 获取【组织机构树列表】列表
     */
    @PreAuthorize("@ss.hasPermi('laboratory:checkbill:list')")
    @GetMapping("/orgTree")
    public AjaxResult orgTree(SysDept dept) {
        return success(deptService.selectOrgTreeList(dept));
    }

    //验证单物料信息

    /**
     * 查询验证单物料信息列表
     */
    @PreAuthorize("@ss.hasPermi('laboratory:checkbill:thinglist')")
    @GetMapping("/thinglist")
    public TableDataInfo listThing(LabCheckBillThing labCheckBillThing) {
        startPage();
        List<LabCheckBillThing> list = labCheckBillThingService.selectLabCheckBillThingList(labCheckBillThing);
        return getDataTable(list);
    }

    ////获取物料计量单位下拉
    @PreAuthorize("@ss.hasPermi('laboratory:checkbill:thinglist')")
    @GetMapping("/thingunitselect")
    public AjaxResult getThingUnitSelect() {
        AjaxResult ajax = AjaxResult.success();
        EmsEnergyUnit emsEnergyUnit = new EmsEnergyUnit();
        List<EmsEnergyUnit> list = emsEnergyUnitService.selectEmsEnergyUnitList(emsEnergyUnit);
        List<SelectArrayItem> rl = SelectUtils.ConvertSelectArray(list, "id", "unitType");
        ajax.put(AjaxResult.DATA_TAG, rl);
        return ajax;
    }

    /**
     * 导出验证单物料信息列表
     */
    @PreAuthorize("@ss.hasPermi('laboratory:checkbill:thingexport')")
    @Log(title = "验证单物料信息", businessType = BusinessType.EXPORT)
    @PostMapping("/thingexport")
    public void exportThing(HttpServletResponse response, LabCheckBillThing labCheckBillThing) {
        List<LabCheckBillThing> list = labCheckBillThingService.selectLabCheckBillThingList(labCheckBillThing);
        ExcelUtil<LabCheckBillThing> util = new ExcelUtil<LabCheckBillThing>(LabCheckBillThing.class);
        util.exportExcel(response, list, "验证单物料信息数据");
    }

    /**
     * 获取验证单物料信息详细信息
     */
    @PreAuthorize("@ss.hasPermi('laboratory:checkbill:thingquery')")
    @GetMapping(value = "/thingquery/{id}")
    public AjaxResult getThingInfo(@PathVariable("id") Long id) {
        return success(labCheckBillThingService.selectLabCheckBillThingById(id));
    }

    /**
     * 新增验证单物料信息
     */
    @PreAuthorize("@ss.hasPermi('laboratory:checkbill:thingadd')")
    @Log(title = "验证单物料信息", businessType = BusinessType.INSERT)
    @PostMapping("/thingadd")
    public AjaxResult addThing(@RequestBody LabCheckBillThing labCheckBillThing) {
        return toAjax(labCheckBillThingService.insertLabCheckBillThing(labCheckBillThing));
    }

    /**
     * 修改验证单物料信息
     */
    @PreAuthorize("@ss.hasPermi('laboratory:checkbill:thingedit')")
    @Log(title = "验证单物料信息", businessType = BusinessType.UPDATE)
    @PutMapping(value = "/thingedit")
    public AjaxResult editThing(@RequestBody LabCheckBillThing labCheckBillThing) {
        return toAjax(labCheckBillThingService.updateLabCheckBillThing(labCheckBillThing));
    }

    /**
     * 删除验证单物料信息
     */
    @PreAuthorize("@ss.hasPermi('laboratory:checkbill:thingremove')")
    @Log(title = "验证单物料信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/thingremove/{ids}")
    public AjaxResult removeThing(@PathVariable Long[] ids) {
        return toAjax(labCheckBillThingService.deleteLabCheckBillThingByIds(ids));
    }
    //验证单仪表

    /**
     * 查询验证单仪表列表
     */
    @PreAuthorize("@ss.hasPermi('laboratory:checkbill:meterlist')")
    @GetMapping("/meterlist")
    public TableDataInfo listMeter(LabCheckBillMeter labCheckBillMeter) {
        startPage();
        List<LabCheckBillMeter> list = labCheckBillMeterService.selectLabCheckBillMeterList(labCheckBillMeter);
        return getDataTable(list);
    }

    /**
     * 查询验证单单个仪表[历史]记录
     */
    @PreAuthorize("@ss.hasPermi('laboratory:checkbill:meterlist')")
    @GetMapping("/meterHistory")
    public AjaxResult historyMeter(EmsMeterparams emsMeterparams) {
        AjaxResult ajax = AjaxResult.success();
        //EmsMeterparams emsMeterparams = new EmsMeterparams();
        emsMeterparams.setParamstate(1L);
        //emsMeterparams.setMeterid(labCheckBillMeter.getMeterId());
        List<EmsMeterparams> listParams = emsMeterparamsService.selectEmsMeterparamsList(emsMeterparams);

        ArrayList<Map<String, String>> listHead = new ArrayList<>();
        Map<String, String> pt1 = new HashMap<>();
        pt1.put("name", "序号");
        pt1.put("value", "id");
        listHead.add(pt1);
        Map<String, String> pt = new HashMap<>();
        pt.put("name", "时间");
        pt.put("value", "dataTime");
        listHead.add(pt);


        if (listParams != null && listParams.size() > 0) {
            for (EmsMeterparams param : listParams) {
                Map<String, String> p = new HashMap<>();
                p.put("name", param.getParamcaption());
                p.put("value", param.getParamcode());
                listHead.add(p);
            }
        }
        //截止时间需要加1s[截止时间是开区间]
        Date endTime = TimeUnits.getDateMs(emsMeterparams.getParamHistoryEndTime(), 1000);
        StringBuilder sb = new StringBuilder();
        sb.append("from(bucket: \"" + bucket + "\")");
        sb.append("|>range(start: " + TimeUnits.parseDateByFormat(emsMeterparams.getParamHistoryStartTime(), "yyyy-MM-dd'T'HH:mm:ss") + "+08:00, stop: " + TimeUnits.parseDateByFormat(endTime, "yyyy-MM-dd'T'HH:mm:ss") + "+08:00)");
        sb.append("|> filter(fn: (r) => r[\"_measurement\"] == \"opcua_merterid_" + emsMeterparams.getMeterid() + "\")");
        //sb.append("|>pivot(rowKey:[\"_time\"],columnKey:[\"_field\"],valueColumn:\"_value\")");
        sb.append("|> timeShift(duration:8h)");
        InfluxDBClient influxDBClient = null;
        influxDBClient = InfluxDBClientFactory.create(url, token.toCharArray());
        List<FluxTable> tables = influxDBClient.getQueryApi().query(sb.toString(), org);
        //数据集合
        List<Map<String, Object>> dataList = new ArrayList<>();
        Map<String, Map<String, Object>> timeMap = new HashMap<>();
        int i = 0;
        String tempTime = "";
        for (FluxTable table : tables) {
            for (FluxRecord record : table.getRecords()) {

                Map<String, Object> obj = record.getValues();
                Map<String, Object> res = null;
                String time = obj.get("_time").toString().replace("T", " ").replace("Z", "");
                if (timeMap.keySet().contains(time)) {
                    res = timeMap.get(time);
                } else {
                    //新增
                    i++;
                    res = new HashMap<>();
                    res.put("dataTime", time);
                    res.put("id", i);
                    timeMap.put(time, res);
                    dataList.add(res);
                }
                res.put(obj.get("_field").toString(), obj.get("_value"));
                //dataList.add(res);
            }
        }
        HashMap resultMap = new HashMap();
        resultMap.put("dataList", dataList);
        resultMap.put("titleList", listHead);
        ajax.put(AjaxResult.DATA_TAG, resultMap);

        return ajax;
    }

    ////获取能源类型下拉
    @PreAuthorize("@ss.hasPermi('laboratory:checkbill:meterlist')")
    @GetMapping("/energyselect")
    public AjaxResult getEnergySelect() {
        AjaxResult ajax = AjaxResult.success();
        EmsEnergy emsEnergy = new EmsEnergy();
        List<EmsEnergy> list = emsEnergyService.selectEmsEnergyList(emsEnergy);
        List<SelectArrayItem> rl = SelectUtils.ConvertSelectArray(list, "id", "energyname");
        ajax.put(AjaxResult.DATA_TAG, rl);
//        //zyh 測試
//        LabCheckBillMeter labCheckBillMeter1 = new LabCheckBillMeter();
//        labCheckBillMeter1.setMeterId(1L);
//        try {
//            Date day = TimeUnits.getDateByStr("2025-05-13 09:10:00", "yyyy-MM-dd HH:mm:ss");
//            Date  sday = TimeUnits.getDateByStr("2025-05-13 09:00:00", "yyyy-MM-dd HH:mm:ss");
//            labCheckBillMeter1.setParamHistoryStartTime(sday);
//            labCheckBillMeter1.setParamHistoryEndTime(day);
//            historyMeter(labCheckBillMeter1);
//        } catch (Exception e) {
//            e.printStackTrace();
//        }

        return ajax;
    }

    ////获取计量类型下拉
    @PreAuthorize("@ss.hasPermi('laboratory:checkbill:meterlist')")
    @GetMapping("/metertypeselect")
    public AjaxResult getMeterTypeSelect() {
        AjaxResult ajax = AjaxResult.success();
        SysNodeType sysNodeType = new SysNodeType();
        //计量器具
        sysNodeType.setNodeClassId(1004L);
        List<SysNodeType> list = sysNodeTypeService.selectSysNodeTypeList(sysNodeType);
        List<SelectArrayItem> rl = SelectUtils.ConvertSelectArray(list, "nodeTypeId", "nodeType");
        ajax.put(AjaxResult.DATA_TAG, rl);
        return ajax;
    }

    /**
     * 导出验证单仪表列表
     */
    @PreAuthorize("@ss.hasPermi('laboratory:checkbill:meterexport')")
    @Log(title = "验证单仪表", businessType = BusinessType.EXPORT)
    @PostMapping("/meterexport")
    public void exportMeter(HttpServletResponse response, LabCheckBillMeter labCheckBillMeter) {
        List<LabCheckBillMeter> list = labCheckBillMeterService.selectLabCheckBillMeterList(labCheckBillMeter);
        ExcelUtil<LabCheckBillMeter> util = new ExcelUtil<LabCheckBillMeter>(LabCheckBillMeter.class);
        util.exportExcel(response, list, "验证单仪表数据");
    }

    /**
     * 获取验证单仪表详细信息
     */
    @PreAuthorize("@ss.hasPermi('laboratory:checkbill:meterquery')")
    @GetMapping(value = "/meterquery/{id}")
    public AjaxResult getMeterInfo(@PathVariable("id") Long id) {
        return success(labCheckBillMeterService.selectLabCheckBillMeterById(id));
    }

    /**
     * 配置验证单仪表信息【包含新增和删除】
     */
    @PreAuthorize("@ss.hasPermi('laboratory:checkbill:meteredit')")
    @Log(title = "验证单仪表", businessType = BusinessType.UPDATE)
    @PutMapping("/meteredit")
    public AjaxResult editMeter(@RequestBody LabCheckBillMeter labCheckBillMeter) {
        //根据类型获取所有仪表信息
        List<LabCheckBillMeter> listAdd = new ArrayList<>();
        LabCheckBillMeter objType = new LabCheckBillMeter();
        objType.setMetertypeid(labCheckBillMeter.getMetertypeid());
        objType.setCheckBillId(labCheckBillMeter.getCheckBillId());
        List<LabCheckBillMeter> listConfig = labCheckBillMeterService.selectLabCheckBillMeterList(objType);
        if (labCheckBillMeter.getConfigMeterIds() != null && !labCheckBillMeter.getConfigMeterIds().isEmpty()) {
            String[] listInput = labCheckBillMeter.getConfigMeterIds().split(",");
            List<LabCheckBillMeter> listDelPart = new ArrayList<>();
            if (listConfig != null && listConfig.size() > 0) {
                //判断哪些删除
                for (LabCheckBillMeter del : listConfig) {
                    Boolean save = false;
                    for (String str : listInput) {
                        if (del.getMeterId().toString().equals(str)) {
                            //保留
                            save = true;
                            break;
                        }
                    }
                    if (!save) {
                        listDelPart.add(del);
                    }
                }
                //找到新增
                for (String str : listInput) {
                    Boolean isExist = false;
                    if (str == null || str.isEmpty()) {
                        continue;
                    }
                    for (LabCheckBillMeter del : listConfig) {
                        if (del.getMeterId().toString().equals(str)) {
                            //已存在，不做处理
                            isExist = true;
                            break;
                        }
                    }
                    if (!isExist) {
                        //新增
                        LabCheckBillMeter add = new LabCheckBillMeter();
                        add.setCheckBillId(labCheckBillMeter.getCheckBillId());
                        add.setMeterId(Long.parseLong(str));
                        listAdd.add(add);
                    }
                }

            } else {
                //全部新增
                for (String meterid : listInput) {
                    if (meterid != null && !meterid.isEmpty()) {
                        LabCheckBillMeter add = new LabCheckBillMeter();
                        add.setCheckBillId(labCheckBillMeter.getCheckBillId());
                        add.setMeterId(Long.parseLong(meterid));
                        listAdd.add(add);
                    }
                }
            }
            //执行新增
            Integer count = 0;
            if (listAdd != null && listAdd.size() > 0) {
                for (LabCheckBillMeter add : listAdd) {
                    count = count + labCheckBillMeterService.insertLabCheckBillMeter(add);
                }
            }
            //执行删除
            if (listDelPart != null && listDelPart.size() > 0) {
                Long[] delIds = new Long[listDelPart.size()];
                for (Integer i = 0; i < listDelPart.size(); i++) {
                    delIds[i] = listDelPart.get(i).getId();
                }
                count = count + labCheckBillMeterService.deleteLabCheckBillMeterByIds(delIds);
            }
            return toAjax(count > 0);
        } else {
            //已配置的全部删除
            if (listConfig != null && listConfig.size() > 0) {
                List<Long> listDel = new ArrayList<>();
                Long[] delIds = new Long[listConfig.size()];
                for (Integer i = 0; i < listConfig.size(); i++) {
                    delIds[i] = listConfig.get(i).getId();
                }
                return toAjax(labCheckBillMeterService.deleteLabCheckBillMeterByIds(delIds));
            } else {
                return success("没有需要删除或新增的数据，处理完毕");
            }
        }
    }

    /**
     * 获取验证单仪表详细信息
     */
    @PreAuthorize("@ss.hasPermi('laboratory:checkbill:meteredit')")
    @GetMapping(value = "/configmeterlist")
    public AjaxResult getConfigMeterInfo(LabCheckBillMeter labCheckBillMeter) {
        AjaxResult ajax = AjaxResult.success();
        EmsMeters emsMeters = new EmsMeters();
        emsMeters.setMeterstate(1L);
        emsMeters.setMetertypeid(labCheckBillMeter.getMetertypeid());
        List<EmsMeters> le = emsMetersService.selectEmsMetersList(emsMeters);
        List<SelectArrayItem> rl = SelectUtils.ConvertSelectArray(le, "id", "metername");
        HashMap<String, Object> map = new HashMap<>();
        map.put("allmeters", rl);
        List<LabCheckBillMeter> list = labCheckBillMeterService.selectLabCheckBillMeterList(labCheckBillMeter);
        List<Long> listConfig = new ArrayList<>();
        for (LabCheckBillMeter obj : list) {
            listConfig.add(obj.getMeterId());
        }
        map.put("configmeters", listConfig);
        ajax.put(AjaxResult.DATA_TAG, map);
        return ajax;
    }


    //验证单设备信息
    ////获取计量类型下拉
    @PreAuthorize("@ss.hasPermi('laboratory:checkbill:devicelist')")
    @GetMapping("/devicetypeselect")
    public AjaxResult getDeviceTypeSelect() {
        AjaxResult ajax = AjaxResult.success();
        SysNodeType sysNodeType = new SysNodeType();
        //设备
        sysNodeType.setNodeClassId(1003L);
        List<SysNodeType> list = sysNodeTypeService.selectSysNodeTypeList(sysNodeType);
        List<SelectArrayItem> rl = SelectUtils.ConvertSelectArray(list, "nodeTypeId", "nodeType");
        ajax.put(AjaxResult.DATA_TAG, rl);
        return ajax;
    }

    /**
     * 查询验证单设备列表
     */
    @PreAuthorize("@ss.hasPermi('laboratory:checkbill:devicelist')")
    @GetMapping("/devicelist")
    public TableDataInfo listDevice(LabCheckBillDevice labCheckBillDevice) {
        startPage();
        List<LabCheckBillDevice> list = labCheckBillDeviceService.selectLabCheckBillDeviceList(labCheckBillDevice);
        return getDataTable(list);
    }

    //设备历史数据
    @PreAuthorize("@ss.hasPermi('laboratory:checkbill:devicelist')")
    @GetMapping("/deviceHistory")
    public AjaxResult historyDevice(EmsNodeparams emsNodeparams) {
        AjaxResult ajax = AjaxResult.success();
        //EmsNodeparams emsNodeparams=new EmsNodeparams();
        emsNodeparams.setParamstate(1L);
        //emsNodeparams.setNodeid(labCheckBillDevice.getDeviceId());
        List<EmsNodeparams> listParams = emsNodeparamsService.selectEmsNodeparamsList(emsNodeparams);
        ArrayList<Map<String, String>> listHead = new ArrayList<>();
        Map<String, String> pt1 = new HashMap<>();
        pt1.put("name", "序号");
        pt1.put("value", "id");
        listHead.add(pt1);
        Map<String, String> pt = new HashMap<>();
        pt.put("name", "时间");
        pt.put("value", "dataTime");
        listHead.add(pt);

        if (listParams != null && listParams.size() > 0) {
            for (EmsNodeparams param : listParams) {
                Map<String, String> p = new HashMap<>();
                p.put("name", param.getParamcaption());
                p.put("value", param.getParamcode());
                listHead.add(p);
            }
        }
        Date endTime = TimeUnits.getDateMs(emsNodeparams.getParamHistoryEndTime(), 1000);
        StringBuilder sb = new StringBuilder();
        sb.append("from(bucket: \"" + bucket + "\")");
        sb.append("|>range(start: " + TimeUnits.parseDateByFormat(emsNodeparams.getParamHistoryStartTime(), "yyyy-MM-dd'T'HH:mm:ss") + "+08:00, stop: " + TimeUnits.parseDateByFormat(endTime, "yyyy-MM-dd'T'HH:mm:ss") + "+08:00)");
        sb.append("|> filter(fn: (r) => r[\"_measurement\"] == \"opcua_deviceid_" + emsNodeparams.getNodeid() + "\")");
        // sb.append("|>pivot(rowKey:[\"_time\"],columnKey:[\"_field\"],valueColumn:\"_value\")");
        sb.append("|> timeShift(duration:8h)");
        InfluxDBClient influxDBClient = null;
        influxDBClient = InfluxDBClientFactory.create(url, token.toCharArray());
        List<FluxTable> tables = influxDBClient.getQueryApi().query(sb.toString(), org);
        //数据集合
        List<Map<String, Object>> dataList = new ArrayList<>();
        Map<String, Map<String, Object>> timeMap = new HashMap<>();
        int i = 0;
        String tempTime = "";
        for (FluxTable table : tables) {
            for (FluxRecord record : table.getRecords()) {

                Map<String, Object> obj = record.getValues();
                Map<String, Object> res = null;
                String time = obj.get("_time").toString().replace("T", " ").replace("Z", "");
                if (timeMap.keySet().contains(time)) {
                    res = timeMap.get(time);
                } else {
                    //新增
                    i++;
                    res = new HashMap<>();
                    res.put("dataTime", time);
                    res.put("id", i);
                    timeMap.put(time, res);
                    dataList.add(res);
                }
                res.put(obj.get("_field").toString(), obj.get("_value"));
                //dataList.add(res);
            }
        }
        HashMap resultMap = new HashMap();
        resultMap.put("dataList", dataList);
        resultMap.put("titleList", listHead);
        ajax.put(AjaxResult.DATA_TAG, resultMap);

        return ajax;
    }

    /**
     * 导出验证单设备列表
     */
    @PreAuthorize("@ss.hasPermi('laboratory:checkbill:deviceexport')")
    @Log(title = "验证单设备", businessType = BusinessType.EXPORT)
    @PostMapping("/deviceexport")
    public void exportDevice(HttpServletResponse response, LabCheckBillDevice labCheckBillDevice) {
        List<LabCheckBillDevice> list = labCheckBillDeviceService.selectLabCheckBillDeviceList(labCheckBillDevice);
        ExcelUtil<LabCheckBillDevice> util = new ExcelUtil<LabCheckBillDevice>(LabCheckBillDevice.class);
        util.exportExcel(response, list, "验证单设备数据");
    }

    /**
     * 获取验证单设备详细信息
     */
    @PreAuthorize("@ss.hasPermi('laboratory:checkbill:devicequery')")
    @GetMapping(value = "/devicequery/{id}")
    public AjaxResult getDeviceInfo(@PathVariable("id") Long id) {
        return success(labCheckBillDeviceService.selectLabCheckBillDeviceById(id));
    }

    /**
     * 获取验证单设备配置信息
     */
    @PreAuthorize("@ss.hasPermi('laboratory:checkbill:deviceedit')")
    @GetMapping(value = "/configdevicelist")
    public AjaxResult getConfigDeviceInfo(LabCheckBillDevice labCheckBillDevice) {
        AjaxResult ajax = AjaxResult.success();
        SysDept sysDept = new SysDept();
        sysDept.setNodeClassId(1003L);
        sysDept.setNodeTypeId(labCheckBillDevice.getNodeTypeId());
        sysDept.setStatus("0");
        List<SysDept> le = deptService.selectDeptList(sysDept);
        List<SelectArrayItem> rl = SelectUtils.ConvertSelectArray(le, "deptId", "deptName");
        HashMap<String, Object> map = new HashMap<>();
        map.put("alldevices", rl);

        List<LabCheckBillDevice> list = labCheckBillDeviceService.selectLabCheckBillDeviceList(labCheckBillDevice);
        List<Long> listConfig = new ArrayList<>();
        for (LabCheckBillDevice obj : list) {
            listConfig.add(obj.getDeviceId());
        }
        map.put("configdevices", listConfig);
        ajax.put(AjaxResult.DATA_TAG, map);
        return ajax;
    }

    /**
     * 修改验证单设备
     */
    @PreAuthorize("@ss.hasPermi('laboratory:checkbill:deviceedit')")
    @Log(title = "验证单设备", businessType = BusinessType.UPDATE)
    @PutMapping("/deviceedit")
    public AjaxResult editDevice(@RequestBody LabCheckBillDevice labCheckBillDevice) {
        //根据类型获取所有仪表信息
        List<LabCheckBillDevice> listAdd = new ArrayList<>();
        LabCheckBillDevice objType = new LabCheckBillDevice();
        objType.setNodeTypeId(labCheckBillDevice.getNodeTypeId());
        objType.setCheckBillId(labCheckBillDevice.getCheckBillId());
        List<LabCheckBillDevice> listConfig = labCheckBillDeviceService.selectLabCheckBillDeviceList(objType);
        if (labCheckBillDevice.getConfigDeviceIds() != null && !labCheckBillDevice.getConfigDeviceIds().isEmpty()) {
            String[] listInput = labCheckBillDevice.getConfigDeviceIds().split(",");
            List<LabCheckBillDevice> listDelPart = new ArrayList<>();
            if (listConfig != null && listConfig.size() > 0) {
                //判断哪些删除
                for (LabCheckBillDevice del : listConfig) {
                    Boolean save = false;
                    for (String str : listInput) {
                        if (del.getDeviceId().toString().equals(str)) {
                            //保留
                            save = true;
                            break;
                        }
                    }
                    if (!save) {
                        listDelPart.add(del);
                    }
                }
                //找到新增
                for (String str : listInput) {
                    Boolean isExist = false;
                    if (str == null || str.isEmpty()) {
                        continue;
                    }
                    for (LabCheckBillDevice del : listConfig) {
                        if (del.getDeviceId().toString().equals(str)) {
                            //已存在，不做处理
                            isExist = true;
                            break;
                        }
                    }
                    if (!isExist) {
                        //新增
                        LabCheckBillDevice add = new LabCheckBillDevice();
                        add.setCheckBillId(labCheckBillDevice.getCheckBillId());
                        add.setDeviceId(Long.parseLong(str));
                        listAdd.add(add);
                    }
                }

            } else {
                //全部新增
                for (String meterid : listInput) {
                    if (meterid != null && !meterid.isEmpty()) {
                        LabCheckBillDevice add = new LabCheckBillDevice();
                        add.setCheckBillId(labCheckBillDevice.getCheckBillId());
                        add.setDeviceId(Long.parseLong(meterid));
                        listAdd.add(add);
                    }
                }
            }
            //执行新增
            Integer count = 0;
            if (listAdd != null && listAdd.size() > 0) {
                for (LabCheckBillDevice add : listAdd) {
                    count = count + labCheckBillDeviceService.insertLabCheckBillDevice(add);
                }
            }
            //执行删除
            if (listDelPart != null && listDelPart.size() > 0) {
                Long[] delIds = new Long[listDelPart.size()];
                for (Integer i = 0; i < listDelPart.size(); i++) {
                    delIds[i] = listDelPart.get(i).getId();
                }
                count = count + labCheckBillDeviceService.deleteLabCheckBillDeviceByIds(delIds);
            }
            return toAjax(count > 0);
        } else {
            //已配置的全部删除
            if (listConfig != null && listConfig.size() > 0) {
                List<Long> listDel = new ArrayList<>();
                Long[] delIds = new Long[listConfig.size()];
                for (Integer i = 0; i < listConfig.size(); i++) {
                    delIds[i] = listConfig.get(i).getId();
                }
                return toAjax(labCheckBillDeviceService.deleteLabCheckBillDeviceByIds(delIds));
            } else {
                return success("没有需要删除或新增的数据，处理完毕");
            }
        }
    }

    //【验证单检化验数据】

    /**
     * 查询验证单检化验数据列表
     */
    @PreAuthorize("@ss.hasPermi('laboratory:checkbill:testlist')")
    @GetMapping("/testlist")
    public TableDataInfo listTest(LabCheckBillTest labCheckBillTest) {
        //预处理,开始和结束时间范围
        if (labCheckBillTest.getTestTimeRange() != null && !labCheckBillTest.getTestTimeRange().isEmpty()) {
            String[] srs = labCheckBillTest.getTestTimeRange().split(",");
            labCheckBillTest.setTestTimeRangeStart(srs[0]);
            labCheckBillTest.setTestTimeRangeEnd(srs[1]);
        }
        startPage();
        List<LabCheckBillTest> list = labCheckBillTestService.selectLabCheckBillTestList(labCheckBillTest);
        return getDataTable(list);
    }

    /**
     * 导出验证单检化验数据列表
     */
    @PreAuthorize("@ss.hasPermi('laboratory:checkbill:testexport')")
    @Log(title = "验证单检化验数据", businessType = BusinessType.EXPORT)
    @PostMapping("/testexport")
    public void exportTest(HttpServletResponse response, LabCheckBillTest labCheckBillTest) {
        List<LabCheckBillTest> list = labCheckBillTestService.selectLabCheckBillTestList(labCheckBillTest);
        ExcelUtil<LabCheckBillTest> util = new ExcelUtil<LabCheckBillTest>(LabCheckBillTest.class);
        util.exportExcel(response, list, "验证单检化验数据数据");
    }

    /**
     * 获取验证单检化验数据详细信息
     */
    @PreAuthorize("@ss.hasPermi('laboratory:checkbill:testquery')")
    @GetMapping(value = "/testquery/{id}")
    public AjaxResult getTestInfo(@PathVariable("id") Long id) {
        return success(labCheckBillTestService.selectLabCheckBillTestById(id));
    }

    /**
     * 新增验证单检化验数据
     */
    @PreAuthorize("@ss.hasPermi('laboratory:checkbill:testadd')")
    @Log(title = "验证单检化验数据", businessType = BusinessType.INSERT)
    @PostMapping("/testadd")
    public AjaxResult addTest(@RequestBody LabCheckBillTest labCheckBillTest) {
        return toAjax(labCheckBillTestService.insertLabCheckBillTest(labCheckBillTest));
    }

    /**
     * 修改验证单检化验数据
     */
    @PreAuthorize("@ss.hasPermi('laboratory:checkbill:testedit')")
    @Log(title = "验证单检化验数据", businessType = BusinessType.UPDATE)
    @PutMapping("/testedit")
    public AjaxResult editTest(@RequestBody LabCheckBillTest labCheckBillTest) {
        return toAjax(labCheckBillTestService.updateLabCheckBillTest(labCheckBillTest));
    }

    /**
     * 删除验证单检化验数据
     */
    @PreAuthorize("@ss.hasPermi('laboratory:checkbill:testremove')")
    @Log(title = "验证单检化验数据", businessType = BusinessType.DELETE)
    @DeleteMapping("/testremove/{ids}")
    public AjaxResult removeTest(@PathVariable Long[] ids) {
        return toAjax(labCheckBillTestService.deleteLabCheckBillTestByIds(ids));
    }
    //【验证单能耗】

    /**
     * 查询验证单能耗列表
     */
    @PreAuthorize("@ss.hasPermi('laboratory:checkbill:energylist')")
    @GetMapping("/energylist")
    public TableDataInfo listEnergyUse(LabCheckBillEnergy labCheckBillEnergy) {
        startPage();
        List<LabCheckBillEnergy> list = labCheckBillEnergyService.selectLabCheckBillEnergyList(labCheckBillEnergy);
        return getDataTable(list);
    }

    ////获取能耗计量单位下拉
    @PreAuthorize("@ss.hasPermi('laboratory:checkbill:energylist')")
    @GetMapping("/energyunitselect")
    public AjaxResult getEnergyUseUnitSelect() {
        AjaxResult ajax = AjaxResult.success();
        EmsEnergyUnit emsEnergyUnit = new EmsEnergyUnit();
        List<EmsEnergyUnit> list = emsEnergyUnitService.selectEmsEnergyUnitList(emsEnergyUnit);
        List<SelectArrayItem> rl = SelectUtils.ConvertSelectArray(list, "id", "unitType");
        ajax.put(AjaxResult.DATA_TAG, rl);
        return ajax;
    }

    ////获取能耗计量单位下拉
    @PreAuthorize("@ss.hasPermi('laboratory:checkbill:energylist')")
    @GetMapping("/energymeterselect")
    public AjaxResult getEnergyUseMeterSelect() {
        AjaxResult ajax = AjaxResult.success();
        EmsMeters emsMeters = new EmsMeters();
        emsMeters.setMeterstate(1L);
        List<EmsMeters> list = emsMetersService.selectEmsMetersList(emsMeters);
        List<SelectArrayItem> rl = SelectUtils.ConvertSelectArray(list, "id", "metername");
        ajax.put(AjaxResult.DATA_TAG, rl);
        return ajax;
    }

    ////获取能耗页面能源类型下拉
    @PreAuthorize("@ss.hasPermi('laboratory:checkbill:meterlist')")
    @GetMapping("/energyuseenergyselect")
    public AjaxResult getEnergyUseEnergySelect() {
        AjaxResult ajax = AjaxResult.success();
        EmsEnergy emsEnergy = new EmsEnergy();
        List<EmsEnergy> list = emsEnergyService.selectEmsEnergyList(emsEnergy);
        List<SelectArrayItem> rl = SelectUtils.ConvertSelectArray(list, "id", "energyname");
        ajax.put(AjaxResult.DATA_TAG, rl);
        return ajax;
    }

    /**
     * 导出验证单能耗列表
     */
    @PreAuthorize("@ss.hasPermi('laboratory:checkbill:energyexport')")
    @Log(title = "验证单能耗", businessType = BusinessType.EXPORT)
    @PostMapping("/energyexport")
    public void exportEnergyUse(HttpServletResponse response, LabCheckBillEnergy labCheckBillEnergy) {
        List<LabCheckBillEnergy> list = labCheckBillEnergyService.selectLabCheckBillEnergyList(labCheckBillEnergy);
        ExcelUtil<LabCheckBillEnergy> util = new ExcelUtil<LabCheckBillEnergy>(LabCheckBillEnergy.class);
        util.exportExcel(response, list, "验证单能耗数据");
    }

    /**
     * 获取验证单能耗详细信息
     */
    @PreAuthorize("@ss.hasPermi('laboratory:checkbill:energyquery')")
    @GetMapping(value = "/energyquery/{id}")
    public AjaxResult getEnergyUseInfo(@PathVariable("id") Long id) {

        try{
            LabCheckBillEnergy labCheckBillEnergy=new LabCheckBillEnergy();
            labCheckBillEnergy.setCheckBillId(8L);
            calcEnergyUse(labCheckBillEnergy);
        }catch (Exception e)
        {

        }

        return success(labCheckBillEnergyService.selectLabCheckBillEnergyById(id));
    }

    /**
     * 新增验证单能耗
     */
    @PreAuthorize("@ss.hasPermi('laboratory:checkbill:energyadd')")
    @Log(title = "验证单能耗", businessType = BusinessType.INSERT)
    @PostMapping("/energyadd")
    public AjaxResult addEnergyUse(@RequestBody LabCheckBillEnergy labCheckBillEnergy) {
        return toAjax(labCheckBillEnergyService.insertLabCheckBillEnergy(labCheckBillEnergy));
    }

    /**
     * 修改验证单能耗
     */
    @PreAuthorize("@ss.hasPermi('laboratory:checkbill:energyedit')")
    @Log(title = "验证单能耗", businessType = BusinessType.UPDATE)
    @PutMapping("/energyedit")
    public AjaxResult editEnergyUse(@RequestBody LabCheckBillEnergy labCheckBillEnergy) {
        return toAjax(labCheckBillEnergyService.updateLabCheckBillEnergy(labCheckBillEnergy));
    }

    /**
     * 验证单能耗 获取历史数据进行计算
     */
    @PreAuthorize("@ss.hasPermi('laboratory:checkbill:energyedit')")
    @Log(title = "验证单能耗计算", businessType = BusinessType.UPDATE)
    @PutMapping("/energycalc")
    public AjaxResult calcEnergyUse(@RequestBody LabCheckBillEnergy labCheckBillEnergy) {
        //计算验证单所有仪表的能耗
        //1、获取验证单的实验时间，计算开始和结束时间，需要取整10s的数据
        LabCheckBill labCheckBill = labCheckBillService.selectLabCheckBillByBillId(labCheckBillEnergy.getCheckBillId());
        Date startTimeEnd = labCheckBill.getSatrtTime();
        //往前5分钟
        Date startTimeStart = TimeUnits.getDateMs(startTimeEnd, -300000);
        Date endTimeStart = labCheckBill.getEndTime();
        //结束时间往后5分钟,后面开区间
        Date endTimeEnd = TimeUnits.getDateMs(endTimeStart, 300000);
        //labCheckBillService
        //2、先获取所有关联仪表的累计量，没有配置累计量的仪表，初始化值为0
        LabCheckBillMeter labCheckBillMeter = new LabCheckBillMeter();
        labCheckBillMeter.setCheckBillId(labCheckBillEnergy.getCheckBillId());
        List<LabCheckBillMeter> listMeter = labCheckBillMeterService.selectLabCheckBillMeterList(labCheckBillMeter);
        Map<Long, LabCheckBillEnergy> mapEnergyUse = new HashMap<>();
        if (listMeter != null && listMeter.size() > 0) {
            String meterids = "";
            for (LabCheckBillMeter meter : listMeter) {
                meterids += meter.getMeterId() + ",";
                LabCheckBillEnergy eu = new LabCheckBillEnergy();
                eu.setCheckBillId(labCheckBillEnergy.getCheckBillId());
                eu.setEnergyId(meter.getEnergyid());
                eu.setMeterId(meter.getMeterId());
                eu.setRatio(meter.getRatio());
                eu.setStartTime(startTimeEnd);//初始化起始和截止时间
                eu.setEndTime(endTimeEnd);
                eu.setQuantity(0D);
                eu.setUnitid(0L);//计量单位id,需要仪表获取
                eu.setRemark("计算初始化");
                mapEnergyUse.put(meter.getMeterId(), eu);
            }
            if (meterids.length() > 0) {
                meterids = meterids.substring(0, meterids.length() - 1);
                //获取累计参数
                EmsMeterparams emsMeterparams = new EmsMeterparams();
                emsMeterparams.setParamtype(1L);
                emsMeterparams.setParamstate(1L);
                emsMeterparams.setMeteridString(meterids);
                List<EmsMeterparams> listParams = emsMeterparamsService.selectEmsMeterparamsList(emsMeterparams);
                //根据参数去取值
                if (listParams != null && listParams.size() > 0) {
                    InfluxDBClient influxDBClient = null;
                    influxDBClient = InfluxDBClientFactory.create(url, token.toCharArray());
                    for (EmsMeterparams param : listParams) {
                        //获取保存数据
                        LabCheckBillEnergy eu = mapEnergyUse.get(param.getMeterid());
                        try {
                            //获取起始读数
                            StringBuilder sbSql = new StringBuilder();
                            sbSql.append("from(bucket: \"" + bucket + "\")");
                            sbSql.append("|> range(start: " + TimeUnits.parseDate(startTimeStart).replace(" ", "T") + "+08:00, stop: " + TimeUnits.parseDate(TimeUnits.getDateMs(startTimeEnd, 1000)).replace(" ", "T") + "+08:00)" +
                                    "  |> filter(fn: (r) => r[\"_measurement\"] == \"opcua_merterid_" + param.getMeterid() + "\")");
                            sbSql.append("|> filter(fn: (r) => r[\"_field\"] == \"" + param.getParamcode() + "\") ");
                            sbSql.append("|>last()|>pivot(rowKey:[\"_time\"],columnKey:[\"_field\"],valueColumn:\"_value\")|> timeShift(duration:8h)");
                            List<FluxTable> tables = influxDBClient.getQueryApi().query(sbSql.toString(), org);

                            for (FluxTable table : tables) {
                                for (FluxRecord record : table.getRecords()) {

                                    Map<String, Object> obj = record.getValues();
                                    String time = obj.get("_time").toString().replace("T", " ").replace("Z", "");
                                    eu.setStartTime(TimeUnits.getDateByStr(time, "yyyy-MM-dd HH:mm:ss"));
                                    if (obj.get(param.getParamcode()) != null) {
                                        eu.setStartReading(Double.parseDouble(obj.get(param.getParamcode()).toString()));
                                    }
                                }
                            }
                            //获取截止读数
                            sbSql = new StringBuilder();
                            sbSql.append("from(bucket: \"" + bucket + "\")");
                            sbSql.append("|> range(start: " + TimeUnits.parseDate(endTimeStart).replace(" ", "T") + "+08:00, stop: " + TimeUnits.parseDate(TimeUnits.getDateMs(endTimeEnd, 1000)).replace(" ", "T") + "+08:00)" +
                                    "  |> filter(fn: (r) => r[\"_measurement\"] == \"opcua_merterid_" + param.getMeterid() + "\")");
                            sbSql.append("|> filter(fn: (r) => r[\"_field\"] == \"" + param.getParamcode() + "\") ");
                            sbSql.append("|>first()|>pivot(rowKey:[\"_time\"],columnKey:[\"_field\"],valueColumn:\"_value\")|> timeShift(duration:8h)");
                            tables = influxDBClient.getQueryApi().query(sbSql.toString(), org);

                            for (FluxTable table : tables) {
                                for (FluxRecord record : table.getRecords()) {
                                    Map<String, Object> obj = record.getValues();
                                    String time = obj.get("_time").toString().replace("T", " ").replace("Z", "");
                                    eu.setEndTime(TimeUnits.getDateByStr(time, "yyyy-MM-dd HH:mm:ss"));
                                    if (obj.get(param.getParamcode()) != null) {
                                        eu.setEndReading(Double.parseDouble(obj.get(param.getParamcode()).toString()));
                                    }
                                }
                            }
                            //计算结果
                            eu.setQuantity((eu.getEndReading() - eu.getStartReading()) * eu.getRatio());
                            eu.setRemark("正常计算");
                        } catch (Exception e) {
                            //计算出错
                            eu.setRemark("计算异常");
                        }
                    }
                    //关闭
                    if (influxDBClient != null) {
                        influxDBClient.close();
                    }

                    //判断是否有值，是新增，还是修改
                    if (mapEnergyUse.size() > 0) {
                        //获取已有值
                        LabCheckBillEnergy oldQuery = new LabCheckBillEnergy();
                        oldQuery.setCheckBillId(labCheckBillEnergy.getCheckBillId());
                        List<LabCheckBillEnergy> listOld = labCheckBillEnergyService.selectLabCheckBillEnergyList(oldQuery);
                        for (LabCheckBillEnergy data : mapEnergyUse.values()) {
                            try {
                                Boolean hasOldData = false;
                                if (listOld != null && listOld.size() > 0) {
                                    for (LabCheckBillEnergy oldData : listOld) {
                                        if (oldData.getMeterId() == data.getMeterId()) {
                                            data.setId(oldData.getId());
                                            hasOldData = true;
                                            break;
                                        }
                                    }
                                }
                                if (hasOldData) {
                                    labCheckBillEnergyService.updateLabCheckBillEnergy(data);
                                } else {
                                    labCheckBillEnergyService.insertLabCheckBillEnergy(data);
                                }
                            } catch (Exception e) {

                            }
                        }
                    }
                }

            }
        } else {
            //验证没有配置仪表信息
            return error("没有获取到验证单配置的仪表信息");
        }

        return success("处理完毕");
    }

    /**
     * 删除验证单能耗
     */
    @PreAuthorize("@ss.hasPermi('laboratory:checkbill:energyremove')")
    @Log(title = "验证单能耗", businessType = BusinessType.DELETE)
    @DeleteMapping("/energyremove/{ids}")
    public AjaxResult removeEnergy(@PathVariable Long[] ids) {
        return toAjax(labCheckBillEnergyService.deleteLabCheckBillEnergyByIds(ids));
    }

}
