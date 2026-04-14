package com.ruoyi.system.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.system.domain.ProductionInventory2;
import com.ruoyi.system.domain.StockingInventory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.ProductionOutboundMapper;
import com.ruoyi.system.domain.ProductionOutbound;
import com.ruoyi.system.service.IProductionOutboundService;
import com.ruoyi.common.core.text.Convert;

/**
 * 生产出库Service业务层处理
 * 
 * @author fjs
 * @date 2025-10-21
 */
@Service
public class ProductionOutboundServiceImpl implements IProductionOutboundService 
{
    @Autowired
    private ProductionOutboundMapper productionOutboundMapper;
    @Autowired
    private ProductionInventory2ServiceImpl productionInventory2Service;

    /**
     * 查询生产出库
     * 
     * @param productionId 生产出库主键
     * @return 生产出库
     */
    @Override
    public ProductionOutbound selectProductionOutboundByProductionId(Long productionId)
    {
        return productionOutboundMapper.selectProductionOutboundByProductionId(productionId);
    }

    /**
     * 查询生产出库列表
     * 
     * @param productionOutbound 生产出库
     * @return 生产出库
     */
    @Override
    public List<ProductionOutbound> selectProductionOutboundList(ProductionOutbound productionOutbound)
    {
        return productionOutboundMapper.selectProductionOutboundList(productionOutbound);
    }

    /**
     * 新增生产出库
     * 
     * @param productionOutbound 生产出库
     * @return 结果
     */
    @Override
    public int insertProductionOutbound(ProductionOutbound productionOutbound)
    {
        productionOutbound.setCreateTime(DateUtils.getNowDate());
        if(productionOutboundMapper.insertProductionOutbound(productionOutbound)>0){
            //先查询入库记录
            ProductionInventory2 productionInventory2 = new ProductionInventory2();
            productionInventory2.setCustomerName(productionOutbound.getProductionName());
            productionInventory2.setTypesOfFabric(productionOutbound.getTypesOfFabric());
//            productionInventory2.setSpecification(productionOutbound.getSpecification());

            List<ProductionInventory2> productionInventory2s = productionInventory2Service.selectProductionInventory2List(productionInventory2);
            //更新库存
            ProductionInventory2 productionInventory = productionInventory2s.get(0);
            productionInventory.setNum(productionInventory.getNum()-productionOutbound.getNum());
            productionInventory.setSquare4(productionInventory.getSquare4().subtract(productionOutbound.getSquare()));
            productionInventory.setSquare3(productionInventory.getSquare3().add(productionOutbound.getSquare()));
            productionInventory.setUpdateTime(DateUtils.getNowDate());
            return productionInventory2Service.updateProductionInventory2(productionInventory);
        }else {
            return 0;
        }
    }

    /**
     * 修改生产出库
     * 
     * @param productionOutbound 生产出库
     * @return 结果
     */
    @Override
    public int updateProductionOutbound(ProductionOutbound productionOutbound)
    {
        productionOutbound.setUpdateTime(DateUtils.getNowDate());
        return productionOutboundMapper.updateProductionOutbound(productionOutbound);
    }

    /**
     * 批量删除生产出库
     * 
     * @param productionIds 需要删除的生产出库主键
     * @return 结果
     */
    @Override
    public int deleteProductionOutboundByProductionIds(String productionIds)
    {
        return productionOutboundMapper.deleteProductionOutboundByProductionIds(Convert.toStrArray(productionIds));
    }

    /**
     * 删除生产出库信息
     * 
     * @param productionId 生产出库主键
     * @return 结果
     */
    @Override
    public int deleteProductionOutboundByProductionId(Long productionId)
    {
        return productionOutboundMapper.deleteProductionOutboundByProductionId(productionId);
    }
}
