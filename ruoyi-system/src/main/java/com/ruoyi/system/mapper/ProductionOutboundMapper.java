package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.ProductionOutbound;

/**
 * 生产出库Mapper接口
 * 
 * @author fjs
 * @date 2025-10-21
 */
public interface ProductionOutboundMapper 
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
     * 删除生产出库
     * 
     * @param productionId 生产出库主键
     * @return 结果
     */
    public int deleteProductionOutboundByProductionId(Long productionId);

    /**
     * 批量删除生产出库
     * 
     * @param productionIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteProductionOutboundByProductionIds(String[] productionIds);
}
