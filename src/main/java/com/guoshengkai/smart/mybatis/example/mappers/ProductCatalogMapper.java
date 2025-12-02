package com.guoshengkai.smart.mybatis.example.mappers;

import com.guoshengkai.smart.mybatis.example.entity.ProductCatalog;
import ink.icoding.smartmybatis.mapper.base.SmartMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * 演示用的商品信息 Mapper，映射 example_product_catalog 表。
 * @author guoshengkai
 */
@Mapper
public interface ProductCatalogMapper extends SmartMapper<ProductCatalog> {
}
