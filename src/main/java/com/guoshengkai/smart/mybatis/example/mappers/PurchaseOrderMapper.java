package com.guoshengkai.smart.mybatis.example.mappers;

import com.guoshengkai.smart.mybatis.example.entity.PurchaseOrder;
import ink.icoding.smartmybatis.mapper.base.SmartMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * 演示用的采购订单 Mapper，映射 example_purchase_order 表。
 * @author guoshengkai
 */
@Mapper
public interface PurchaseOrderMapper extends SmartMapper<PurchaseOrder> {
}
