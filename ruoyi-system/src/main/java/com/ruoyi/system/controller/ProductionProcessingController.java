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
import com.ruoyi.system.domain.ProductionProcessing;
import com.ruoyi.system.service.IProductionProcessingService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 生产订单Controller
 * 
 * @author fjs
 * @date 2025-10-16
 */
@Controller
@RequestMapping("/system/process")
public class ProductionProcessingController extends BaseController
{
    private String prefix = "system/process";

    @Autowired
    private IProductionProcessingService productionProcessingService;

    @RequiresPermissions("system:process:view")
    @GetMapping()
    public String processing()
    {
        return prefix + "/process";
    }

    /**
     * 查询生产订单列表
     */
    @RequiresPermissions("system:process:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(ProductionProcessing productionProcessing)
    {
        startPage();
        List<ProductionProcessing> list = productionProcessingService.selectProductionProcessingList(productionProcessing);
        return getDataTable(list);
    }

    /**
     * 导出生产订单列表
     */
    @RequiresPermissions("system:process:export")
    @Log(title = "生产订单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(ProductionProcessing productionProcessing)
    {
        List<ProductionProcessing> list = productionProcessingService.selectProductionProcessingList(productionProcessing);
        ExcelUtil<ProductionProcessing> util = new ExcelUtil<ProductionProcessing>(ProductionProcessing.class);
        return util.exportExcel(list, "生产订单数据");
    }

    /**
     * 新增生产订单
     */
    @RequiresPermissions("system:process:add")
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存生产订单
     */
    @RequiresPermissions("system:process:add")
    @Log(title = "生产订单", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(ProductionProcessing productionProcessing)
    {
        return toAjax(productionProcessingService.insertProductionProcessing(productionProcessing));
    }

    /**
     * 修改生产订单
     */
    @RequiresPermissions("system:process:edit")
    @GetMapping("/edit/{productionId}")
    public String edit(@PathVariable("productionId") Long productionId, ModelMap mmap)
    {
        ProductionProcessing productionProcessing = productionProcessingService.selectProductionProcessingByProductionId(productionId);
        mmap.put("productionProcessing", productionProcessing);
        return prefix + "/edit";
    }

    /**
     * 修改保存生产订单
     */
    @RequiresPermissions("system:process:edit")
    @Log(title = "生产订单", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(ProductionProcessing productionProcessing)
    {
        return toAjax(productionProcessingService.updateProductionProcessing(productionProcessing));
    }

    /**
     * 删除生产订单
     */
    @RequiresPermissions("system:process:remove")
    @Log(title = "生产订单", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(productionProcessingService.deleteProductionProcessingByProductionIds(ids));
    }
}
