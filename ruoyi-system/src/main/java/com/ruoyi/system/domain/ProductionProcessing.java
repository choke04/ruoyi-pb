package com.ruoyi.system.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 生产订单对象 production_processing
 * 
 * @author fjs
 * @date 2025-10-16
 */
public class ProductionProcessing extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 入库ID */
    private Long productionId;

    /** 客户姓名 */
    @Excel(name = "客户姓名")
    private String customerName;

    /** 布料种类 */
    @Excel(name = "布料种类")
    private String typesOfFabric;

    /** 规格 */
    @Excel(name = "规格")
    private String specification;

    /** 数量 */
    @Excel(name = "数量")
    private Long num;

    /** 平方 */
    @Excel(name = "平方")
    private BigDecimal square;

    /** 实际用料（平方） */
    @Excel(name = "实际用料（平方）")
    private BigDecimal square2;

    /** 入库时间 */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Excel(name = "入库时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date stockingTime;

    /** 加工费 */
    @Excel(name = "加工费")
    private BigDecimal processingFee;

    /** 备注 */
    @Excel(name = "备注")
    private String remark;

    public String getRemark()
    {
        return remark;
    }

    public void setRemark(String remark)
    {
        this.remark = remark;
    }

    public void setProductionId(Long productionId) 
    {
        this.productionId = productionId;
    }

    public Long getProductionId() 
    {
        return productionId;
    }

    public void setCustomerName(String customerName) 
    {
        this.customerName = customerName;
    }

    public String getCustomerName() 
    {
        return customerName;
    }

    public void setTypesOfFabric(String typesOfFabric) 
    {
        this.typesOfFabric = typesOfFabric;
    }

    public String getTypesOfFabric() 
    {
        return typesOfFabric;
    }

    public void setSpecification(String specification) 
    {
        this.specification = specification;
    }

    public String getSpecification() 
    {
        return specification;
    }

    public void setNum(Long num) 
    {
        this.num = num;
    }

    public Long getNum() 
    {
        return num;
    }

    public void setSquare(BigDecimal square) 
    {
        this.square = square;
    }

    public BigDecimal getSquare() 
    {
        return square;
    }

    public void setSquare2(BigDecimal square2) 
    {
        this.square2 = square2;
    }

    public BigDecimal getSquare2() 
    {
        return square2;
    }

    public void setStockingTime(Date stockingTime) 
    {
        this.stockingTime = stockingTime;
    }

    public Date getStockingTime() 
    {
        return stockingTime;
    }

    public void setProcessingFee(BigDecimal processingFee) 
    {
        this.processingFee = processingFee;
    }

    public BigDecimal getProcessingFee() 
    {
        return processingFee;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("productionId", getProductionId())
            .append("customerName", getCustomerName())
            .append("typesOfFabric", getTypesOfFabric())
            .append("specification", getSpecification())
            .append("num", getNum())
            .append("square", getSquare())
            .append("square2", getSquare2())
            .append("stockingTime", getStockingTime())
            .append("processingFee", getProcessingFee())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}
