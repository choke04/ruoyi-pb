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
import com.ruoyi.system.domain.ProductionInventory2;
import com.ruoyi.system.service.IProductionInventory2Service;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 生产库存Controller
 * 
 * @author fjs
 * @date 2025-10-21
 */
@Controller
@RequestMapping("/system/Inventory2")
public class ProductionInventory2Controller extends BaseController
{
    private String prefix = "system/Inventory2";

    @Autowired
    private IProductionInventory2Service productionInventory2Service;

    @RequiresPermissions("system:Inventory2:view")
    @GetMapping()
    public String Inventory2()
    {
        return prefix + "/Inventory2";
    }

    /**
     * 查询生产库存列表
     */
    @RequiresPermissions("system:Inventory2:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(ProductionInventory2 productionInventory2)
    {
        startPage();
        List<ProductionInventory2> list = productionInventory2Service.selectProductionInventory2List(productionInventory2);
        return getDataTable(list);
    }

    /**
     * 导出生产库存列表
     */
    @RequiresPermissions("system:Inventory2:export")
    @Log(title = "生产库存", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(ProductionInventory2 productionInventory2)
    {
        List<ProductionInventory2> list = productionInventory2Service.selectProductionInventory2List(productionInventory2);
        ExcelUtil<ProductionInventory2> util = new ExcelUtil<ProductionInventory2>(ProductionInventory2.class);
        return util.exportExcel(list, "生产库存数据");
    }

    /**
     * 新增生产库存
     */
    @RequiresPermissions("system:Inventory2:add")
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存生产库存
     */
    @RequiresPermissions("system:Inventory2:add")
    @Log(title = "生产库存", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(ProductionInventory2 productionInventory2)
    {
        return toAjax(productionInventory2Service.insertProductionInventory2(productionInventory2));
    }

    /**
     * 修改生产库存
     */
    @RequiresPermissions("system:Inventory2:edit")
    @GetMapping("/edit/{productionId}")
    public String edit(@PathVariable("productionId") Long productionId, ModelMap mmap)
    {
        ProductionInventory2 productionInventory2 = productionInventory2Service.selectProductionInventory2ByProductionId(productionId);
        mmap.put("productionInventory2", productionInventory2);
        return prefix + "/edit";
    }

    /**
     * 修改保存生产库存
     */
    @RequiresPermissions("system:Inventory2:edit")
    @Log(title = "生产库存", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(ProductionInventory2 productionInventory2)
    {
        return toAjax(productionInventory2Service.updateProductionInventory2(productionInventory2));
    }

    /**
     * 删除生产库存
     */
    @RequiresPermissions("system:Inventory2:remove")
    @Log(title = "生产库存", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(productionInventory2Service.deleteProductionInventory2ByProductionIds(ids));
    }
}
