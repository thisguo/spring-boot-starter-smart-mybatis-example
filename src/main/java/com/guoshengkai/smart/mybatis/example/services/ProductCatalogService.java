package com.guoshengkai.smart.mybatis.example.services;

import com.guoshengkai.smart.mybatis.example.entity.ProductCatalog;
import com.guoshengkai.smart.mybatis.example.mappers.ProductCatalogMapper;
import ink.icoding.smartmybatis.entity.expression.Where;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * 商品目录的基本业务逻辑，封装 SmartMapper 以便控制器直接复用。
 */
@Service
@RequiredArgsConstructor
public class ProductCatalogService {

    private final ProductCatalogMapper productCatalogMapper;

    @Transactional(readOnly = true)
    public List<ProductCatalog> listAll() {
        return search(null, null, null);
    }

    @Transactional(readOnly = true)
    public List<ProductCatalog> search(String productName, String sku, Boolean enabled) {
        Where where = Where.where()
                .ifAnd(ProductCatalog::getProductName).like(blankToNull(productName))
                .ifAnd(ProductCatalog::getSku).like(blankToNull(sku))
                .ifAnd(ProductCatalog::getEnabled).eq(enabled);
        return productCatalogMapper.select(where);
    }

    @Transactional(readOnly = true)
    public Optional<ProductCatalog> findById(Long id) {
        return Optional.ofNullable(productCatalogMapper.selectById(id));
    }

    @Transactional
    public ProductCatalog create(ProductCatalog product) {
        productCatalogMapper.insert(product);
        return product;
    }

    @Transactional
    public Optional<ProductCatalog> update(Long id, ProductCatalog product) {
        product.setId(id);
        int affected = productCatalogMapper.updateById(product);
        if (affected == 0) {
            return Optional.empty();
        }
        return Optional.ofNullable(productCatalogMapper.selectById(id));
    }

    @Transactional
    public boolean delete(Long id) {
        return productCatalogMapper.deleteById(id) > 0;
    }

    private String blankToNull(String value) {
        return (value == null || value.isBlank()) ? null : value;
    }
}
