package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.ProductionProcessing;

/**
 * 生产订单Service接口
 * 
 * @author fjs
 * @date 2025-10-16
 */
public interface IProductionProcessingService 
{
    /**
     * 查询生产订单
     * 
     * @param productionId 生产订单主键
     * @return 生产订单
     */
    public ProductionProcessing selectProductionProcessingByProductionId(Long productionId);

    /**
     * 查询生产订单列表
     * 
     * @param productionProcessing 生产订单
     * @return 生产订单集合
     */
    public List<ProductionProcessing> selectProductionProcessingList(ProductionProcessing productionProcessing);

    /**
     * 新增生产订单
     * 
     * @param productionProcessing 生产订单
     * @return 结果
     */
    public int insertProductionProcessing(ProductionProcessing productionProcessing);

    /**
     * 修改生产订单
     * 
     * @param productionProcessing 生产订单
     * @return 结果
     */
    public int updateProductionProcessing(ProductionProcessing productionProcessing);

    /**
     * 批量删除生产订单
     * 
     * @param productionIds 需要删除的生产订单主键集合
     * @return 结果
     */
    public int deleteProductionProcessingByProductionIds(String productionIds);

    /**
     * 删除生产订单信息
     * 
     * @param productionId 生产订单主键
     * @return 结果
     */
    public int deleteProductionProcessingByProductionId(Long productionId);
}
