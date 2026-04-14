package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.ProductionProcessing;

/**
 * 生产订单Mapper接口
 * 
 * @author fjs
 * @date 2025-10-16
 */
public interface ProductionProcessingMapper 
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
     * 删除生产订单
     * 
     * @param productionId 生产订单主键
     * @return 结果
     */
    public int deleteProductionProcessingByProductionId(Long productionId);

    /**
     * 批量删除生产订单
     * 
     * @param productionIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteProductionProcessingByProductionIds(String[] productionIds);
}
