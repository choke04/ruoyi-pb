package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.Cost;

/**
 * 成本记录Service接口
 * 
 * @author fjs
 * @date 2025-10-23
 */
public interface ICostService 
{
    /**
     * 查询成本记录
     * 
     * @param costId 成本记录主键
     * @return 成本记录
     */
    public Cost selectCostByCostId(Long costId);

    /**
     * 查询成本记录列表
     * 
     * @param cost 成本记录
     * @return 成本记录集合
     */
    public List<Cost> selectCostList(Cost cost);

    /**
     * 新增成本记录
     * 
     * @param cost 成本记录
     * @return 结果
     */
    public int insertCost(Cost cost);

    /**
     * 修改成本记录
     * 
     * @param cost 成本记录
     * @return 结果
     */
    public int updateCost(Cost cost);

    /**
     * 批量删除成本记录
     * 
     * @param costIds 需要删除的成本记录主键集合
     * @return 结果
     */
    public int deleteCostByCostIds(String costIds);

    /**
     * 删除成本记录信息
     * 
     * @param costId 成本记录主键
     * @return 结果
     */
    public int deleteCostByCostId(Long costId);
}
