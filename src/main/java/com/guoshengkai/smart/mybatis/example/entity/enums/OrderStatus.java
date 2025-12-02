package com.guoshengkai.smart.mybatis.example.entity.enums;

/**
 * 销售订单状态，供 Smart MyBatis 映射枚举字段使用。
 */
public enum OrderStatus {
    CREATED("已创建"),
    PAID("已支付"),
    SHIPPED("已发货"),
    COMPLETED("已完成"),
    CANCELLED("已取消");

    private final String label;

    OrderStatus(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
