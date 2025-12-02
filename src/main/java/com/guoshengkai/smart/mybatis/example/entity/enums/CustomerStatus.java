package com.guoshengkai.smart.mybatis.example.entity.enums;

/**
 * 客户账户状态枚举，演示 Smart MyBatis 对枚举字段的映射能力。
 */
public enum CustomerStatus {
    ACTIVE("正常"),
    SUSPENDED("已停用"),
    PENDING("待激活");

    private final String label;

    CustomerStatus(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
