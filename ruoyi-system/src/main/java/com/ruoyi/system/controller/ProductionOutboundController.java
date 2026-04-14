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
import com.ruoyi.system.domain.ProductionOutbound;
import com.ruoyi.system.service.IProductionOutboundService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 生产出库Controller
 * 
 * @author fjs
 * @date 2025-10-21
 */
@Controller
@RequestMapping("/system/outbound2")
public class ProductionOutboundController extends BaseController
{
    private String prefix = "system/outbound2";

    @Autowired
    private IProductionOutboundService productionOutboundService;

    @RequiresPermissions("system:outbound:view")
    @GetMapping()
    public String outbound()
    {
        return prefix + "/outbound2";
    }

    /**
     * 查询生产出库列表
     */
    @RequiresPermissions("system:outbound:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(ProductionOutbound productionOutbound)
    {
        startPage();
        List<ProductionOutbound> list = productionOutboundService.selectProductionOutboundList(productionOutbound);
        return getDataTable(list);
    }

    /**
     * 导出生产出库列表
     */
    @RequiresPermissions("system:outbound:export")
    @Log(title = "生产出库", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(ProductionOutbound productionOutbound)
    {
        List<ProductionOutbound> list = productionOutboundService.selectProductionOutboundList(productionOutbound);
        ExcelUtil<ProductionOutbound> util = new ExcelUtil<ProductionOutbound>(ProductionOutbound.class);
        return util.exportExcel(list, "生产出库数据");
    }

    /**
     * 新增生产出库
     */
    @RequiresPermissions("system:outbound:add")
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存生产出库
     */
    @RequiresPermissions("system:outbound:add")
    @Log(title = "生产出库", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(ProductionOutbound productionOutbound)
    {
        return toAjax(productionOutboundService.insertProductionOutbound(productionOutbound));
    }

    /**
     * 修改生产出库
     */
    @RequiresPermissions("system:outbound:edit")
    @GetMapping("/edit/{productionId}")
    public String edit(@PathVariable("productionId") Long productionId, ModelMap mmap)
    {
        ProductionOutbound productionOutbound = productionOutboundService.selectProductionOutboundByProductionId(productionId);
        mmap.put("productionOutbound", productionOutbound);
        return prefix + "/edit";
    }

    /**
     * 修改保存生产出库
     */
    @RequiresPermissions("system:outbound:edit")
    @Log(title = "生产出库", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(ProductionOutbound productionOutbound)
    {
        return toAjax(productionOutboundService.updateProductionOutbound(productionOutbound));
    }

    /**
     * 删除生产出库
     */
    @RequiresPermissions("system:outbound:remove")
    @Log(title = "生产出库", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(productionOutboundService.deleteProductionOutboundByProductionIds(ids));
    }
}
