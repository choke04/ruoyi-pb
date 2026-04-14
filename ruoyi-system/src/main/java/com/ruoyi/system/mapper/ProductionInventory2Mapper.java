package com.ruoyi.system.mapper;

import com.ruoyi.system.domain.ProductionInventory2;

import java.util.List;

/**
 * 生产库存Mapper接口
 * 
 * @author fjs
 * @date 2025-10-21
 */
public interface ProductionInventory2Mapper 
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
     * 删除生产库存
     * 
     * @param productionId 生产库存主键
     * @return 结果
     */
    public int deleteProductionInventory2ByProductionId(Long productionId);

    /**
     * 批量删除生产库存
     * 
     * @param productionIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteProductionInventory2ByProductionIds(String[] productionIds);
}
