package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.StockingInventory;

/**
 * 加工库存Service接口
 * 
 * @author fjs
 * @date 2025-10-21
 */
public interface IStockingInventoryService 
{
    /**
     * 查询加工库存
     * 
     * @param stockingId 加工库存主键
     * @return 加工库存
     */
    public StockingInventory selectStockingInventoryByStockingId(Long stockingId);

    /**
     * 查询加工库存列表
     * 
     * @param stockingInventory 加工库存
     * @return 加工库存集合
     */
    public List<StockingInventory> selectStockingInventoryList(StockingInventory stockingInventory);

    /**
     * 新增加工库存
     * 
     * @param stockingInventory 加工库存
     * @return 结果
     */
    public int insertStockingInventory(StockingInventory stockingInventory);

    /**
     * 修改加工库存
     * 
     * @param stockingInventory 加工库存
     * @return 结果
     */
    public int updateStockingInventory(StockingInventory stockingInventory);

    /**
     * 批量删除加工库存
     * 
     * @param stockingIds 需要删除的加工库存主键集合
     * @return 结果
     */
    public int deleteStockingInventoryByStockingIds(String stockingIds);

    /**
     * 删除加工库存信息
     * 
     * @param stockingId 加工库存主键
     * @return 结果
     */
    public int deleteStockingInventoryByStockingId(Long stockingId);
}
