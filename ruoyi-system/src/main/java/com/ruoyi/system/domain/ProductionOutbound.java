package com.ruoyi.system.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 生产出库对象 production_outbound
 * 
 * @author fjs
 * @date 2025-10-21
 */
public class ProductionOutbound extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 出库ID */
    private Long productionId;

    /** 提货姓名 */
    @Excel(name = "提货姓名")
    private String productionName;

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

    /** 提货时间 */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Excel(name = "提货时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date outboundTime;

    /** 加工费 */
    @Excel(name = "加工费")
    private BigDecimal processingFee;

    public void setProductionId(Long productionId) 
    {
        this.productionId = productionId;
    }

    public Long getProductionId() 
    {
        return productionId;
    }

    public void setProductionName(String productionName) 
    {
        this.productionName = productionName;
    }

    public String getProductionName() 
    {
        return productionName;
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

    public void setOutboundTime(Date outboundTime) 
    {
        this.outboundTime = outboundTime;
    }

    public Date getOutboundTime() 
    {
        return outboundTime;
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
            .append("productionName", getProductionName())
            .append("typesOfFabric", getTypesOfFabric())
            .append("specification", getSpecification())
            .append("num", getNum())
            .append("square", getSquare())
            .append("square2", getSquare2())
            .append("outboundTime", getOutboundTime())
            .append("processingFee", getProcessingFee())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}
