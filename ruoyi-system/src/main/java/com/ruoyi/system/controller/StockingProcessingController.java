package com.ruoyi.system.controller;

import java.util.List;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.system.domain.StockingProcessing;
import com.ruoyi.system.service.IStockingProcessingService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 加工订单Controller
 * 
 * @author ruoyi
 * @date 2025-10-28
 */
@Controller
@RequestMapping("/system/processing")
public class StockingProcessingController extends BaseController
{
    private String prefix = "system/processing";

    @Autowired
    private IStockingProcessingService stockingProcessingService;

    @RequiresPermissions("system:processing:view")
    @GetMapping()
    public String processing()
    {
        return prefix + "/processing";
    }

    /**
     * 查询加工订单列表
     */
    @RequiresPermissions("system:processing:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(StockingProcessing stockingProcessing)
    {
        startPage();
        List<StockingProcessing> list = stockingProcessingService.selectStockingProcessingList(stockingProcessing);
        return getDataTable(list);
    }

    /**
     * 导出加工订单列表
     */
    @RequiresPermissions("system:processing:export")
    @Log(title = "加工订单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(StockingProcessing stockingProcessing)
    {
        List<StockingProcessing> list = stockingProcessingService.selectStockingProcessingList(stockingProcessing);
        ExcelUtil<StockingProcessing> util = new ExcelUtil<StockingProcessing>(StockingProcessing.class);
        return util.exportExcel(list, "加工订单数据");
    }

    /**
     * 新增加工订单
     */
    @RequiresPermissions("system:processing:add")
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存加工订单
     */
    @RequiresPermissions("system:processing:add")
    @Log(title = "加工订单", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(StockingProcessing stockingProcessing)
    {
        return toAjax(stockingProcessingService.insertStockingProcessing(stockingProcessing));
    }

    /**
     * 修改加工订单
     */
    @RequiresPermissions("system:processing:edit")
    @GetMapping("/edit/{stockingId}")
    public String edit(@PathVariable("stockingId") Long stockingId, ModelMap mmap)
    {
        StockingProcessing stockingProcessing = stockingProcessingService.selectStockingProcessingByStockingId(stockingId);
        mmap.put("stockingProcessing", stockingProcessing);
        return prefix + "/edit";
    }

    /**
     * 修改保存加工订单
     */
    @RequiresPermissions("system:processing:edit")
    @Log(title = "加工订单", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(StockingProcessing stockingProcessing)
    {
        return toAjax(stockingProcessingService.updateStockingProcessing(stockingProcessing));
    }

    /**
     * 删除加工订单
     */
    @RequiresPermissions("system:processing:remove")
    @Log(title = "加工订单", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(stockingProcessingService.deleteStockingProcessingByStockingIds(ids));
    }
}
