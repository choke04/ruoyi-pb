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
import com.ruoyi.system.domain.Cost;
import com.ruoyi.system.service.ICostService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 成本记录Controller
 * 
 * @author fjs
 * @date 2025-10-23
 */
@Controller
@RequestMapping("/system/cost")
public class CostController extends BaseController
{
    private String prefix = "system/cost";

    @Autowired
    private ICostService costService;

    @RequiresPermissions("system:cost:view")
    @GetMapping()
    public String cost()
    {
        return prefix + "/cost";
    }

    /**
     * 查询成本记录列表
     */
    @RequiresPermissions("system:cost:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(Cost cost)
    {
        startPage();
        List<Cost> list = costService.selectCostList(cost);
        return getDataTable(list);
    }

    /**
     * 导出成本记录列表
     */
    @RequiresPermissions("system:cost:export")
    @Log(title = "成本记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(Cost cost)
    {
        List<Cost> list = costService.selectCostList(cost);
        ExcelUtil<Cost> util = new ExcelUtil<Cost>(Cost.class);
        return util.exportExcel(list, "成本记录数据");
    }

    /**
     * 新增成本记录
     */
    @RequiresPermissions("system:cost:add")
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存成本记录
     */
    @RequiresPermissions("system:cost:add")
    @Log(title = "成本记录", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(Cost cost)
    {
        return toAjax(costService.insertCost(cost));
    }

    /**
     * 修改成本记录
     */
    @RequiresPermissions("system:cost:edit")
    @GetMapping("/edit/{costId}")
    public String edit(@PathVariable("costId") Long costId, ModelMap mmap)
    {
        Cost cost = costService.selectCostByCostId(costId);
        mmap.put("cost", cost);
        return prefix + "/edit";
    }

    /**
     * 修改保存成本记录
     */
    @RequiresPermissions("system:cost:edit")
    @Log(title = "成本记录", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(Cost cost)
    {
        return toAjax(costService.updateCost(cost));
    }

    /**
     * 删除成本记录
     */
    @RequiresPermissions("system:cost:remove")
    @Log(title = "成本记录", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(costService.deleteCostByCostIds(ids));
    }
}
