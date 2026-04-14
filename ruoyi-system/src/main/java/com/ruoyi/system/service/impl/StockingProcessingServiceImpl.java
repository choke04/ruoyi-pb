package com.ruoyi.system.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.StockingProcessingMapper;
import com.ruoyi.system.domain.StockingProcessing;
import com.ruoyi.system.service.IStockingProcessingService;
import com.ruoyi.common.core.text.Convert;

/**
 * 加工订单Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-10-28
 */
@Service
public class StockingProcessingServiceImpl implements IStockingProcessingService 
{
    @Autowired
    private StockingProcessingMapper stockingProcessingMapper;

    /**
     * 查询加工订单
     * 
     * @param stockingId 加工订单主键
     * @return 加工订单
     */
    @Override
    public StockingProcessing selectStockingProcessingByStockingId(Long stockingId)
    {
        return stockingProcessingMapper.selectStockingProcessingByStockingId(stockingId);
    }

    /**
     * 查询加工订单列表
     * 
     * @param stockingProcessing 加工订单
     * @return 加工订单
     */
    @Override
    public List<StockingProcessing> selectStockingProcessingList(StockingProcessing stockingProcessing)
    {
        return stockingProcessingMapper.selectStockingProcessingList(stockingProcessing);
    }

    /**
     * 新增加工订单
     * 
     * @param stockingProcessing 加工订单
     * @return 结果
     */
    @Override
    public int insertStockingProcessing(StockingProcessing stockingProcessing)
    {
        stockingProcessing.setCreateTime(DateUtils.getNowDate());
        stockingProcessing.setSquare3(stockingProcessing.getSquare().subtract(stockingProcessing.getSquare2()));
        if(stockingProcessing.getProcessingFee()!=null&&stockingProcessing.getSquare2()!=null){
            stockingProcessing.setProcessingFep2(stockingProcessing.getProcessingFee().multiply(stockingProcessing.getSquare2()));
        }
        return stockingProcessingMapper.insertStockingProcessing(stockingProcessing);
    }

    /**
     * 修改加工订单
     * 
     * @param stockingProcessing 加工订单
     * @return 结果
     */
    @Override
    public int updateStockingProcessing(StockingProcessing stockingProcessing)
    {
        stockingProcessing.setUpdateTime(DateUtils.getNowDate());
        stockingProcessing.setSquare3(stockingProcessing.getSquare().subtract(stockingProcessing.getSquare2()));
        if(stockingProcessing.getProcessingFee()!=null&&stockingProcessing.getSquare2()!=null){
            stockingProcessing.setProcessingFep2(stockingProcessing.getProcessingFee().multiply(stockingProcessing.getSquare2()));
        }
        return stockingProcessingMapper.updateStockingProcessing(stockingProcessing);
    }

    /**
     * 批量删除加工订单
     * 
     * @param stockingIds 需要删除的加工订单主键
     * @return 结果
     */
    @Override
    public int deleteStockingProcessingByStockingIds(String stockingIds)
    {
        return stockingProcessingMapper.deleteStockingProcessingByStockingIds(Convert.toStrArray(stockingIds));
    }

    /**
     * 删除加工订单信息
     * 
     * @param stockingId 加工订单主键
     * @return 结果
     */
    @Override
    public int deleteStockingProcessingByStockingId(Long stockingId)
    {
        return stockingProcessingMapper.deleteStockingProcessingByStockingId(stockingId);
    }
}
