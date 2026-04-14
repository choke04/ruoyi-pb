package com.ruoyi.system.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 加工订单对象 stocking_processing
 * 
 * @author ruoyi
 * @date 2025-10-28
 */
public class StockingProcessing extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 入库ID */
    private Long stockingId;

    /** 客户姓名 */
    @Excel(name = "客户姓名")
    private String customerName;

    /** 品名 */
    @Excel(name = "品名")
    private String typeName;

    /** 布料种类 */
    @Excel(name = "布料种类")
    private String typesOfFabric;

    /** 颜色 */
    @Excel(name = "颜色")
    private String colour;

    /** 规格 */
    @Excel(name = "规格")
    private String specification1;

    /** 规格 */
    @Excel(name = "规格")
    private String specification2;

    /** 规格 */
    @Excel(name = "规格")
    private String specification3;

    /** 规格 */
    @Excel(name = "规格")
    private String specification4;

    /** 规格 */
    @Excel(name = "规格")
    private String specification5;

    /** 规格 */
    @Excel(name = "规格")
    private String specification6;

    /** 规格 */
    @Excel(name = "规格")
    private String specification7;

    /** 规格 */
    @Excel(name = "规格")
    private String specification8;

    /** 数量 */
    @Excel(name = "数量")
    private Long num;

    /** 进布平方 */
    @Excel(name = "进布平方")
    private BigDecimal square;

    /** 使用平方 */
    @Excel(name = "使用平方")
    private BigDecimal square2;
    /** 剩余平方 */
    @Excel(name = "剩余平方")
    private BigDecimal square3;

    /** 提货人 */
    @Excel(name = "提货人")
    private String name;

    /** 使用时间 */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Excel(name = "使用时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date useTime;

    /** 入库时间 */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Excel(name = "入库时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date stockingTime;

    /** 提货时间 */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Excel(name = "提货时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date outboundTime;

    /** 加工费 */
    @Excel(name = "加工费")
    private BigDecimal processingFee;

    /** 加工费总金额 */
    @Excel(name = "加工费总金额")
    private BigDecimal processingFep2;

    public void setStockingId(Long stockingId) 
    {
        this.stockingId = stockingId;
    }

    public Long getStockingId() 
    {
        return stockingId;
    }

    public void setCustomerName(String customerName) 
    {
        this.customerName = customerName;
    }

    public String getCustomerName() 
    {
        return customerName;
    }

    public void setTypeName(String typeName) 
    {
        this.typeName = typeName;
    }

    public String getTypeName() 
    {
        return typeName;
    }

    public void setTypesOfFabric(String typesOfFabric) 
    {
        this.typesOfFabric = typesOfFabric;
    }

    public String getTypesOfFabric() 
    {
        return typesOfFabric;
    }

    public void setColour(String colour) 
    {
        this.colour = colour;
    }

    public String getColour() 
    {
        return colour;
    }

    public void setSpecification1(String specification1) 
    {
        this.specification1 = specification1;
    }

    public String getSpecification1() 
    {
        return specification1;
    }

    public void setSpecification2(String specification2) 
    {
        this.specification2 = specification2;
    }

    public String getSpecification2() 
    {
        return specification2;
    }

    public void setSpecification3(String specification3) 
    {
        this.specification3 = specification3;
    }

    public String getSpecification3() 
    {
        return specification3;
    }

    public void setSpecification4(String specification4) 
    {
        this.specification4 = specification4;
    }

    public String getSpecification4() 
    {
        return specification4;
    }

    public void setSpecification5(String specification5) 
    {
        this.specification5 = specification5;
    }

    public String getSpecification5() 
    {
        return specification5;
    }

    public void setSpecification6(String specification6) 
    {
        this.specification6 = specification6;
    }

    public String getSpecification6() 
    {
        return specification6;
    }

    public void setSpecification7(String specification7) 
    {
        this.specification7 = specification7;
    }

    public String getSpecification7() 
    {
        return specification7;
    }

    public void setSpecification8(String specification8) 
    {
        this.specification8 = specification8;
    }

    public String getSpecification8() 
    {
        return specification8;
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

    public void setSquare3(BigDecimal square3)
    {
        this.square3 = square3;
    }

    public BigDecimal getSquare3()
    {
        return square3;
    }

    public void setName(String name) 
    {
        this.name = name;
    }

    public String getName() 
    {
        return name;
    }

    public void setUseTime(Date useTime) 
    {
        this.useTime = useTime;
    }

    public Date getUseTime() 
    {
        return useTime;
    }

    public void setStockingTime(Date stockingTime) 
    {
        this.stockingTime = stockingTime;
    }

    public Date getStockingTime() 
    {
        return stockingTime;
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

    public void setProcessingFep2(BigDecimal processingFep2) 
    {
        this.processingFep2 = processingFep2;
    }

    public BigDecimal getProcessingFep2() 
    {
        return processingFep2;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("stockingId", getStockingId())
            .append("customerName", getCustomerName())
            .append("typeName", getTypeName())
            .append("typesOfFabric", getTypesOfFabric())
            .append("colour", getColour())
            .append("specification1", getSpecification1())
            .append("specification2", getSpecification2())
            .append("specification3", getSpecification3())
            .append("specification4", getSpecification4())
            .append("specification5", getSpecification5())
            .append("specification6", getSpecification6())
            .append("specification7", getSpecification7())
            .append("specification8", getSpecification8())
            .append("num", getNum())
            .append("square", getSquare())
            .append("square2", getSquare2())
            .append("square3", getSquare3())
            .append("name", getName())
            .append("useTime", getUseTime())
            .append("stockingTime", getStockingTime())
            .append("outboundTime", getOutboundTime())
            .append("processingFee", getProcessingFee())
            .append("processingFep2", getProcessingFep2())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}
