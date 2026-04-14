package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.ProductionOutbound;

/**
 * 生产出库Service接口
 * 
 * @author fjs
 * @date 2025-10-21
 */
public interface IProductionOutboundService 
{
    /**
     * 查询生产出库
     * 
     * @param productionId 生产出库主键
     * @return 生产出库
     */
    public ProductionOutbound selectProductionOutboundByProductionId(Long productionId);

    /**
     * 查询生产出库列表
     * 
     * @param productionOutbound 生产出库
     * @return 生产出库集合
     */
    public List<ProductionOutbound> selectProductionOutboundList(ProductionOutbound productionOutbound);

    /**
     * 新增生产出库
     * 
     * @param productionOutbound 生产出库
     * @return 结果
     */
    public int insertProductionOutbound(ProductionOutbound productionOutbound);

    /**
     * 修改生产出库
     * 
     * @param productionOutbound 生产出库
     * @return 结果
     */
    public int updateProductionOutbound(ProductionOutbound productionOutbound);

    /**
     * 批量删除生产出库
     * 
     * @param productionIds 需要删除的生产出库主键集合
     * @return 结果
     */
    public int deleteProductionOutboundByProductionIds(String productionIds);

    /**
     * 删除生产出库信息
     * 
     * @param productionId 生产出库主键
     * @return 结果
     */
    public int deleteProductionOutboundByProductionId(Long productionId);
}
