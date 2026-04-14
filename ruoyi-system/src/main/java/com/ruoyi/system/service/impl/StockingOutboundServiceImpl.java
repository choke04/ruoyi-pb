package com.ruoyi.system.service.impl;

import java.math.BigDecimal;
import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.system.domain.StockingInventory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.StockingOutboundMapper;
import com.ruoyi.system.domain.StockingOutbound;
import com.ruoyi.system.service.IStockingOutboundService;
import com.ruoyi.common.core.text.Convert;

/**
 * 加工出库Service业务层处理
 * 
 * @author fjs
 * @date 2025-10-21
 */
@Service
public class StockingOutboundServiceImpl implements IStockingOutboundService 
{
    @Autowired
    private StockingOutboundMapper stockingOutboundMapper;
    @Autowired
    private StockingInventoryServiceImpl stockingInventoryService;

    /**
     * 查询加工出库
     * 
     * @param outboundId 加工出库主键
     * @return 加工出库
     */
    @Override
    public StockingOutbound selectStockingOutboundByOutboundId(Long outboundId)
    {
        return stockingOutboundMapper.selectStockingOutboundByOutboundId(outboundId);
    }

    /**
     * 查询加工出库列表
     * 
     * @param stockingOutbound 加工出库
     * @return 加工出库
     */
    @Override
    public List<StockingOutbound> selectStockingOutboundList(StockingOutbound stockingOutbound)
    {
        return stockingOutboundMapper.selectStockingOutboundList(stockingOutbound);
    }

    /**
     * 新增加工出库
     * 
     * @param stockingOutbound 加工出库
     * @return 结果
     */
    @Override
    public int insertStockingOutbound(StockingOutbound stockingOutbound)
    {
        stockingOutbound.setCreateTime(DateUtils.getNowDate());
        if(stockingOutboundMapper.insertStockingOutbound(stockingOutbound)>0){
            //先查询入库记录
            StockingInventory stockingInventory = new StockingInventory();
            stockingInventory.setCustomerName(stockingOutbound.getOutboundName());
            stockingInventory.setTypesOfFabric(stockingOutbound.getTypesOfFabric());
//            stockingInventory.setSpecification(stockingOutbound.getSpecification());

            List<StockingInventory> stockingInventories = stockingInventoryService.selectStockingInventoryList(stockingInventory);
// 更新库存
            StockingInventory stockingInventory1 = stockingInventories.get(0);
            stockingInventory1.setNum(stockingInventory1.getNum()-stockingOutbound.getNum());
// 确保 square4 不为 null
            BigDecimal square4 = stockingInventory1.getSquare4() != null ? stockingInventory1.getSquare4() : BigDecimal.ZERO;
            stockingInventory1.setSquare4(square4.subtract(stockingOutbound.getSquare()));
            stockingInventory1.setUpdateTime(DateUtils.getNowDate());
            stockingInventory1.setSquare3(stockingInventory1.getSquare3().add(stockingOutbound.getSquare()));
            return stockingInventoryService.updateStockingInventory(stockingInventory1);
        }else {
            return 0;
        }


    }

    /**
     * 修改加工出库
     * 
     * @param stockingOutbound 加工出库
     * @return 结果
     */
    @Override
    public int updateStockingOutbound(StockingOutbound stockingOutbound)
    {
        stockingOutbound.setUpdateTime(DateUtils.getNowDate());
        return stockingOutboundMapper.updateStockingOutbound(stockingOutbound);

    }

    /**
     * 批量删除加工出库
     * 
     * @param outboundIds 需要删除的加工出库主键
     * @return 结果
     */
    @Override
    public int deleteStockingOutboundByOutboundIds(String outboundIds)
    {
        return stockingOutboundMapper.deleteStockingOutboundByOutboundIds(Convert.toStrArray(outboundIds));
    }

    /**
     * 删除加工出库信息
     * 
     * @param outboundId 加工出库主键
     * @return 结果
     */
    @Override
    public int deleteStockingOutboundByOutboundId(Long outboundId)
    {
        return stockingOutboundMapper.deleteStockingOutboundByOutboundId(outboundId);
    }
}
