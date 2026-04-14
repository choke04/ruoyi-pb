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
import com.ruoyi.system.domain.StockingOutbound;
import com.ruoyi.system.service.IStockingOutboundService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 加工出库Controller
 * 
 * @author fjs
 * @date 2025-10-21
 */
@Controller
@RequestMapping("/system/outbound")
public class StockingOutboundController extends BaseController
{
    private String prefix = "system/outbound";

    @Autowired
    private IStockingOutboundService stockingOutboundService;

    @RequiresPermissions("system:outbound:view")
    @GetMapping()
    public String outbound()
    {
        return prefix + "/outbound";
    }

    /**
     * 查询加工出库列表
     */
    @RequiresPermissions("system:outbound:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(StockingOutbound stockingOutbound)
    {
        startPage();
        List<StockingOutbound> list = stockingOutboundService.selectStockingOutboundList(stockingOutbound);
        return getDataTable(list);
    }

    /**
     * 导出加工出库列表
     */
    @RequiresPermissions("system:outbound:export")
    @Log(title = "加工出库", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(StockingOutbound stockingOutbound)
    {
        List<StockingOutbound> list = stockingOutboundService.selectStockingOutboundList(stockingOutbound);
        ExcelUtil<StockingOutbound> util = new ExcelUtil<StockingOutbound>(StockingOutbound.class);
        return util.exportExcel(list, "加工出库数据");
    }

    /**
     * 新增加工出库
     */
    @RequiresPermissions("system:outbound:add")
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存加工出库
     */
    @RequiresPermissions("system:outbound:add")
    @Log(title = "加工出库", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(StockingOutbound stockingOutbound)
    {
        return toAjax(stockingOutboundService.insertStockingOutbound(stockingOutbound));
    }

    /**
     * 修改加工出库
     */
    @RequiresPermissions("system:outbound:edit")
    @GetMapping("/edit/{outboundId}")
    public String edit(@PathVariable("outboundId") Long outboundId, ModelMap mmap)
    {
        StockingOutbound stockingOutbound = stockingOutboundService.selectStockingOutboundByOutboundId(outboundId);
        mmap.put("stockingOutbound", stockingOutbound);
        return prefix + "/edit";
    }

    /**
     * 修改保存加工出库
     */
    @RequiresPermissions("system:outbound:edit")
    @Log(title = "加工出库", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(StockingOutbound stockingOutbound)
    {
        return toAjax(stockingOutboundService.updateStockingOutbound(stockingOutbound));
    }

    /**
     * 删除加工出库
     */
    @RequiresPermissions("system:outbound:remove")
    @Log(title = "加工出库", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(stockingOutboundService.deleteStockingOutboundByOutboundIds(ids));
    }
}
