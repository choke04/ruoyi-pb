package com.ruoyi.system.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.CostMapper;
import com.ruoyi.system.domain.Cost;
import com.ruoyi.system.service.ICostService;
import com.ruoyi.common.core.text.Convert;

/**
 * 成本记录Service业务层处理
 * 
 * @author fjs
 * @date 2025-10-23
 */
@Service
public class CostServiceImpl implements ICostService 
{
    @Autowired
    private CostMapper costMapper;

    /**
     * 查询成本记录
     * 
     * @param costId 成本记录主键
     * @return 成本记录
     */
    @Override
    public Cost selectCostByCostId(Long costId)
    {
        return costMapper.selectCostByCostId(costId);
    }

    /**
     * 查询成本记录列表
     * 
     * @param cost 成本记录
     * @return 成本记录
     */
    @Override
    public List<Cost> selectCostList(Cost cost)
    {
        return costMapper.selectCostList(cost);
    }

    /**
     * 新增成本记录
     * 
     * @param cost 成本记录
     * @return 结果
     */
    @Override
    public int insertCost(Cost cost)
    {
        cost.setCreateTime(DateUtils.getNowDate());
        return costMapper.insertCost(cost);
    }

    /**
     * 修改成本记录
     * 
     * @param cost 成本记录
     * @return 结果
     */
    @Override
    public int updateCost(Cost cost)
    {
        cost.setUpdateTime(DateUtils.getNowDate());
        return costMapper.updateCost(cost);
    }

    /**
     * 批量删除成本记录
     * 
     * @param costIds 需要删除的成本记录主键
     * @return 结果
     */
    @Override
    public int deleteCostByCostIds(String costIds)
    {
        return costMapper.deleteCostByCostIds(Convert.toStrArray(costIds));
    }

    /**
     * 删除成本记录信息
     * 
     * @param costId 成本记录主键
     * @return 结果
     */
    @Override
    public int deleteCostByCostId(Long costId)
    {
        return costMapper.deleteCostByCostId(costId);
    }
}
