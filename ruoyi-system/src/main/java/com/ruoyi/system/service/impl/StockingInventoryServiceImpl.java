package com.ruoyi.system.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.StockingInventoryMapper;
import com.ruoyi.system.domain.StockingInventory;
import com.ruoyi.system.service.IStockingInventoryService;
import com.ruoyi.common.core.text.Convert;

/**
 * 加工库存Service业务层处理
 * 
 * @author fjs
 * @date 2025-10-21
 */
@Service
public class StockingInventoryServiceImpl implements IStockingInventoryService 
{
    @Autowired
    private StockingInventoryMapper stockingInventoryMapper;

    /**
     * 查询加工库存
     * 
     * @param stockingId 加工库存主键
     * @return 加工库存
     */
    @Override
    public StockingInventory selectStockingInventoryByStockingId(Long stockingId)
    {
        return stockingInventoryMapper.selectStockingInventoryByStockingId(stockingId);
    }

    /**
     * 查询加工库存列表
     * 
     * @param stockingInventory 加工库存
     * @return 加工库存
     */
    @Override
    public List<StockingInventory> selectStockingInventoryList(StockingInventory stockingInventory)
    {
        return stockingInventoryMapper.selectStockingInventoryList(stockingInventory);
    }

    /**
     * 新增加工库存
     * 
     * @param stockingInventory 加工库存
     * @return 结果
     */
    @Override
    public int insertStockingInventory(StockingInventory stockingInventory)
    {
        stockingInventory.setCreateTime(DateUtils.getNowDate());
        return stockingInventoryMapper.insertStockingInventory(stockingInventory);
    }

    /**
     * 修改加工库存
     * 
     * @param stockingInventory 加工库存
     * @return 结果
     */
    @Override
    public int updateStockingInventory(StockingInventory stockingInventory)
    {
        stockingInventory.setUpdateTime(DateUtils.getNowDate());
        return stockingInventoryMapper.updateStockingInventory(stockingInventory);
    }

    /**
     * 批量删除加工库存
     * 
     * @param stockingIds 需要删除的加工库存主键
     * @return 结果
     */
    @Override
    public int deleteStockingInventoryByStockingIds(String stockingIds)
    {
        return stockingInventoryMapper.deleteStockingInventoryByStockingIds(Convert.toStrArray(stockingIds));
    }

    /**
     * 删除加工库存信息
     * 
     * @param stockingId 加工库存主键
     * @return 结果
     */
    @Override
    public int deleteStockingInventoryByStockingId(Long stockingId)
    {
        return stockingInventoryMapper.deleteStockingInventoryByStockingId(stockingId);
    }
}
