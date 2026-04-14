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
import com.ruoyi.system.domain.StockingInventory;
import com.ruoyi.system.service.IStockingInventoryService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 加工库存Controller
 * 
 * @author fjs
 * @date 2025-10-21
 */
@Controller
@RequestMapping("/system/Inventory")
public class StockingInventoryController extends BaseController
{
    private String prefix = "system/Inventory";

    @Autowired
    private IStockingInventoryService stockingInventoryService;

    @RequiresPermissions("system:Inventory:view")
    @GetMapping()
    public String Inventory()
    {
        return prefix + "/Inventory";
    }

    /**
     * 查询加工库存列表
     */
    @RequiresPermissions("system:Inventory:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(StockingInventory stockingInventory)
    {
        startPage();
        List<StockingInventory> list = stockingInventoryService.selectStockingInventoryList(stockingInventory);
        return getDataTable(list);
    }

    /**
     * 导出加工库存列表
     */
    @RequiresPermissions("system:Inventory:export")
    @Log(title = "加工库存", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(StockingInventory stockingInventory)
    {
        List<StockingInventory> list = stockingInventoryService.selectStockingInventoryList(stockingInventory);
        ExcelUtil<StockingInventory> util = new ExcelUtil<StockingInventory>(StockingInventory.class);
        return util.exportExcel(list, "加工库存数据");
    }

    /**
     * 新增加工库存
     */
    @RequiresPermissions("system:Inventory:add")
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存加工库存
     */
    @RequiresPermissions("system:Inventory:add")
    @Log(title = "加工库存", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(StockingInventory stockingInventory)
    {
        return toAjax(stockingInventoryService.insertStockingInventory(stockingInventory));
    }

    /**
     * 修改加工库存
     */
    @RequiresPermissions("system:Inventory:edit")
    @GetMapping("/edit/{stockingId}")
    public String edit(@PathVariable("stockingId") Long stockingId, ModelMap mmap)
    {
        StockingInventory stockingInventory = stockingInventoryService.selectStockingInventoryByStockingId(stockingId);
        mmap.put("stockingInventory", stockingInventory);
        return prefix + "/edit";
    }

    /**
     * 修改保存加工库存
     */
    @RequiresPermissions("system:Inventory:edit")
    @Log(title = "加工库存", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(StockingInventory stockingInventory)
    {
        return toAjax(stockingInventoryService.updateStockingInventory(stockingInventory));
    }

    /**
     * 删除加工库存
     */
    @RequiresPermissions("system:Inventory:remove")
    @Log(title = "加工库存", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(stockingInventoryService.deleteStockingInventoryByStockingIds(ids));
    }
}
