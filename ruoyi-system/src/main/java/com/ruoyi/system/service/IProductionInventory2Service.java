package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.ProductionInventory2;

/**
 * 生产库存Service接口
 * 
 * @author fjs
 * @date 2025-10-21
 */
public interface IProductionInventory2Service 
{
    /**
     * 查询生产库存
     * 
     * @param productionId 生产库存主键
     * @return 生产库存
     */
    public ProductionInventory2 selectProductionInventory2ByProductionId(Long productionId);

    /**
     * 查询生产库存列表
     * 
     * @param productionInventory2 生产库存
     * @return 生产库存集合
     */
    public List<ProductionInventory2> selectProductionInventory2List(ProductionInventory2 productionInventory2);

    /**
     * 新增生产库存
     * 
     * @param productionInventory2 生产库存
     * @return 结果
     */
    public int insertProductionInventory2(ProductionInventory2 productionInventory2);

    /**
     * 修改生产库存
     * 
     * @param productionInventory2 生产库存
     * @return 结果
     */
    public int updateProductionInventory2(ProductionInventory2 productionInventory2);

    /**
     * 批量删除生产库存
     * 
     * @param productionIds 需要删除的生产库存主键集合
     * @return 结果
     */
    public int deleteProductionInventory2ByProductionIds(String productionIds);

    /**
     * 删除生产库存信息
     * 
     * @param productionId 生产库存主键
     * @return 结果
     */
    public int deleteProductionInventory2ByProductionId(Long productionId);
}
