package com.guoshengkai.smart.mybatis.example.entity;

import ink.icoding.smartmybatis.entity.po.PO;
import ink.icoding.smartmybatis.entity.po.enums.ID;
import ink.icoding.smartmybatis.entity.po.enums.TableField;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.Map;

/**
 * 演示用的商品信息实体，映射 example_product_catalog 表。
 * @author guoshengkai
 */
@Getter
@Setter
public class ProductCatalog extends PO {

    @ID
    private Long id;

    @TableField(description = "商品名称", length = 128)
    private String productName;

    @TableField(description = "库存单位", length = 64)
    private String sku;

    @TableField(description = "售价", columnType = "decimal(12,2)")
    private BigDecimal unitPrice;

    @TableField(description = "库存数量")
    private Integer inventoryQuantity;

    @TableField(description = "扩展属性", json = true, columnType = "json")
    private Map<String, Object> attributes;

    @TableField(description = "是否上架")
    private Boolean enabled;
}
