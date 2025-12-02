package com.guoshengkai.smart.mybatis.example.entity;

import com.guoshengkai.smart.mybatis.example.entity.enums.OrderStatus;
import ink.icoding.smartmybatis.entity.po.PO;
import ink.icoding.smartmybatis.entity.po.enums.ID;
import ink.icoding.smartmybatis.entity.po.enums.TableField;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 演示用的订单实体，映射 example_purchase_order 表。
 */
@Getter
@Setter
public class PurchaseOrder extends PO {

    @ID
    private Long id;

    @TableField(description = "订单号", length = 64)
    private String orderNo;

    @TableField(description = "关联客户ID")
    private Long customerId;

    @TableField(description = "订单金额", columnType = "decimal(12,2)")
    private BigDecimal totalAmount;

    @TableField(description = "订单状态", columnType = "varchar(32)")
    private OrderStatus orderStatus;

    @TableField(description = "下单时间", columnType = "datetime")
    private Date placedAt;

    @TableField(description = "修改时间", columnType = "datetime")
    private Date lastUpdatedAt;

    @TableField(value = "shipping_address", description = "配送信息", json = true, columnType = "json")
    private Map<String, Object> shippingAddress;

    @TableField(exist = false, description = "订单行明细")
    private List<OrderLine> orderLines;

    /**
     * 订单行在 Java 层的简单结构，非数据库字段。
     */
    @Data
    public static class OrderLine {
        private Long productId;
        private Integer quantity;
        private BigDecimal lineAmount;
    }
}
