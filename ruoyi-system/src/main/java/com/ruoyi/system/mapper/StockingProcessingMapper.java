package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.StockingProcessing;

/**
 * 加工订单Mapper接口
 * 
 * @author ruoyi
 * @date 2025-10-28
 */
public interface StockingProcessingMapper 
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
     * 删除加工订单
     * 
     * @param stockingId 加工订单主键
     * @return 结果
     */
    public int deleteStockingProcessingByStockingId(Long stockingId);

    /**
     * 批量删除加工订单
     * 
     * @param stockingIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteStockingProcessingByStockingIds(String[] stockingIds);
}
