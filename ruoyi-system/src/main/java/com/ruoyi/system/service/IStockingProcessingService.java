package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.StockingProcessing;

/**
 * 加工订单Service接口
 * 
 * @author ruoyi
 * @date 2025-10-28
 */
public interface IStockingProcessingService 
{
    /**
     * 查询加工订单
     * 
     * @param stockingId 加工订单主键
     * @return 加工订单
     */
    public StockingProcessing selectStockingProcessingByStockingId(Long stockingId);

    /**
     * 查询加工订单列表
     * 
     * @param stockingProcessing 加工订单
     * @return 加工订单集合
     */
    public List<StockingProcessing> selectStockingProcessingList(StockingProcessing stockingProcessing);

    /**
     * 新增加工订单
     * 
     * @param stockingProcessing 加工订单
     * @return 结果
     */
    public int insertStockingProcessing(StockingProcessing stockingProcessing);

    /**
     * 修改加工订单
     * 
     * @param stockingProcessing 加工订单
     * @return 结果
     */
    public int updateStockingProcessing(StockingProcessing stockingProcessing);

    /**
     * 批量删除加工订单
     * 
     * @param stockingIds 需要删除的加工订单主键集合
     * @return 结果
     */
    public int deleteStockingProcessingByStockingIds(String stockingIds);

    /**
     * 删除加工订单信息
     * 
     * @param stockingId 加工订单主键
     * @return 结果
     */
    public int deleteStockingProcessingByStockingId(Long stockingId);
}
