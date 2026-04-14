package com.ruoyi.system.service.impl;

import java.math.BigDecimal;
import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.system.domain.ProductionInventory2;
import com.ruoyi.system.domain.StockingInventory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.ProductionProcessingMapper;
import com.ruoyi.system.domain.ProductionProcessing;
import com.ruoyi.system.service.IProductionProcessingService;
import com.ruoyi.common.core.text.Convert;

/**
 * 生产订单Service业务层处理
 * 
 * @author fjs
 * @date 2025-10-16
 */
@Service
public class ProductionProcessingServiceImpl implements IProductionProcessingService 
{
    @Autowired
    private ProductionProcessingMapper productionProcessingMapper;
    @Autowired
    private ProductionInventory2ServiceImpl productionInventory2Service;

    /**
     * 查询生产订单
     * 
     * @param productionId 生产订单主键
     * @return 生产订单
     */
    @Override
    public ProductionProcessing selectProductionProcessingByProductionId(Long productionId)
    {
        return productionProcessingMapper.selectProductionProcessingByProductionId(productionId);
    }

    /**
     * 查询生产订单列表
     * 
     * @param productionProcessing 生产订单
     * @return 生产订单
     */
    @Override
    public List<ProductionProcessing> selectProductionProcessingList(ProductionProcessing productionProcessing)
    {
        return productionProcessingMapper.selectProductionProcessingList(productionProcessing);
    }

    /**
     * 新增生产订单
     * 
     * @param productionProcessing 生产订单
     * @return 结果
     */
    @Override
    public int insertProductionProcessing(ProductionProcessing productionProcessing)
    {
        productionProcessing.setCreateTime(DateUtils.getNowDate());
        if(productionProcessingMapper.insertProductionProcessing(productionProcessing)>0){
            //增加库存
            ProductionInventory2 productionInventory2 = new ProductionInventory2();
            productionInventory2.setCustomerName(productionProcessing.getCustomerName());
            productionInventory2.setTypesOfFabric(productionProcessing.getTypesOfFabric());
//            productionInventory2.setSpecification(productionProcessing.getSpecification());
            //先查询是否存在入库记录
            List<ProductionInventory2> stockingInventories = productionInventory2Service.selectProductionInventory2List(productionInventory2);
            if(stockingInventories.size()==0){
                productionInventory2.setNum(productionProcessing.getNum());
                productionInventory2.setSquare(productionProcessing.getSquare());
                productionInventory2.setSquare2(productionProcessing.getSquare2());
                productionInventory2.setSquare3(new BigDecimal(0));
                productionInventory2.setSquare4(productionProcessing.getSquare());
                productionInventory2.setProcessingFee(productionProcessing.getProcessingFee());
                productionInventory2.setCreateTime(DateUtils.getNowDate());
                return productionInventory2Service.insertProductionInventory2(productionInventory2);
            }else {
                //更新库存d
                ProductionInventory2 productionInventory = stockingInventories.get(0);
                productionInventory.setNum(productionInventory.getNum()+productionProcessing.getNum());
                productionInventory.setSquare(productionInventory.getSquare().add(productionProcessing.getSquare()));
                productionInventory.setSquare2(productionInventory.getSquare2().add(productionProcessing.getSquare2()));
                productionInventory.setSquare4(productionInventory.getSquare4().add(productionProcessing.getSquare()));
                productionInventory.setUpdateTime(DateUtils.getNowDate());
                return productionInventory2Service.updateProductionInventory2(productionInventory);
            }

        }else {
            return 0;
        }
    }

    /**
     * 修改生产订单
     * 
     * @param productionProcessing 生产订单
     * @return 结果
     */
    @Override
    public int updateProductionProcessing(ProductionProcessing productionProcessing)
    {
        productionProcessing.setUpdateTime(DateUtils.getNowDate());
        return productionProcessingMapper.updateProductionProcessing(productionProcessing);
    }

    /**
     * 批量删除生产订单
     * 
     * @param productionIds 需要删除的生产订单主键
     * @return 结果
     */
    @Override
    public int deleteProductionProcessingByProductionIds(String productionIds)
    {
        return productionProcessingMapper.deleteProductionProcessingByProductionIds(Convert.toStrArray(productionIds));
    }

    /**
     * 删除生产订单信息
     * 
     * @param productionId 生产订单主键
     * @return 结果
     */
    @Override
    public int deleteProductionProcessingByProductionId(Long productionId)
    {
        return productionProcessingMapper.deleteProductionProcessingByProductionId(productionId);
    }
}
