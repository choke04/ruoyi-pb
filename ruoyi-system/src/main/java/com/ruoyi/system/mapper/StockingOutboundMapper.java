package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.StockingOutbound;

/**
 * 加工出库Mapper接口
 * 
 * @author fjs
 * @date 2025-10-21
 */
public interface StockingOutboundMapper 
{
    /**
     * 查询加工出库
     * 
     * @param outboundId 加工出库主键
     * @return 加工出库
     */
    public StockingOutbound selectStockingOutboundByOutboundId(Long outboundId);

    /**
     * 查询加工出库列表
     * 
     * @param stockingOutbound 加工出库
     * @return 加工出库集合
     */
    public List<StockingOutbound> selectStockingOutboundList(StockingOutbound stockingOutbound);

    /**
     * 新增加工出库
     * 
     * @param stockingOutbound 加工出库
     * @return 结果
     */
    public int insertStockingOutbound(StockingOutbound stockingOutbound);

    /**
     * 修改加工出库
     * 
     * @param stockingOutbound 加工出库
     * @return 结果
     */
    public int updateStockingOutbound(StockingOutbound stockingOutbound);

    /**
     * 删除加工出库
     * 
     * @param outboundId 加工出库主键
     * @return 结果
     */
    public int deleteStockingOutboundByOutboundId(Long outboundId);

    /**
     * 批量删除加工出库
     * 
     * @param outboundIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteStockingOutboundByOutboundIds(String[] outboundIds);
}
