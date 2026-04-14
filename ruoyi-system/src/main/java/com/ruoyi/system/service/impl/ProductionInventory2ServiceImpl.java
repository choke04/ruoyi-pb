package com.ruoyi.system.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.ProductionInventory2Mapper;
import com.ruoyi.system.domain.ProductionInventory2;
import com.ruoyi.system.service.IProductionInventory2Service;
import com.ruoyi.common.core.text.Convert;

/**
 * 生产库存Service业务层处理
 * 
 * @author fjs
 * @date 2025-10-21
 */
@Service
public class ProductionInventory2ServiceImpl implements IProductionInventory2Service 
{
    @Autowired
    private ProductionInventory2Mapper productionInventory2Mapper;

    /**
     * 查询生产库存
     * 
     * @param productionId 生产库存主键
     * @return 生产库存
     */
    @Override
    public ProductionInventory2 selectProductionInventory2ByProductionId(Long productionId)
    {
        return productionInventory2Mapper.selectProductionInventory2ByProductionId(productionId);
    }

    /**
     * 查询生产库存列表
     * 
     * @param productionInventory2 生产库存
     * @return 生产库存
     */
    @Override
    public List<ProductionInventory2> selectProductionInventory2List(ProductionInventory2 productionInventory2)
    {
        return productionInventory2Mapper.selectProductionInventory2List(productionInventory2);
    }

    /**
     * 新增生产库存
     * 
     * @param productionInventory2 生产库存
     * @return 结果
     */
    @Override
    public int insertProductionInventory2(ProductionInventory2 productionInventory2)
    {
        productionInventory2.setCreateTime(DateUtils.getNowDate());
        return productionInventory2Mapper.insertProductionInventory2(productionInventory2);
    }

    /**
     * 修改生产库存
     * 
     * @param productionInventory2 生产库存
     * @return 结果
     */
    @Override
    public int updateProductionInventory2(ProductionInventory2 productionInventory2)
    {
        productionInventory2.setUpdateTime(DateUtils.getNowDate());
        return productionInventory2Mapper.updateProductionInventory2(productionInventory2);
    }

    /**
     * 批量删除生产库存
     * 
     * @param productionIds 需要删除的生产库存主键
     * @return 结果
     */
    @Override
    public int deleteProductionInventory2ByProductionIds(String productionIds)
    {
        return productionInventory2Mapper.deleteProductionInventory2ByProductionIds(Convert.toStrArray(productionIds));
    }

    /**
     * 删除生产库存信息
     * 
     * @param productionId 生产库存主键
     * @return 结果
     */
    @Override
    public int deleteProductionInventory2ByProductionId(Long productionId)
    {
        return productionInventory2Mapper.deleteProductionInventory2ByProductionId(productionId);
    }
}
