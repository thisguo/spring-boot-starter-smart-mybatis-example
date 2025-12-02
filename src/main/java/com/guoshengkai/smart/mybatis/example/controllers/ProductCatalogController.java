package com.guoshengkai.smart.mybatis.example.controllers;

import com.guoshengkai.smart.mybatis.example.entity.ProductCatalog;
import com.guoshengkai.smart.mybatis.example.services.ProductCatalogService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

/**
 * 商品目录控制器，提供最常见的产品信息维护接口。
 * @author guoshengkai
 */
@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductCatalogController {

    private final ProductCatalogService productCatalogService;

    @GetMapping
    public List<ProductCatalog> listAll(@RequestParam(value = "productName", required = false) String productName,
                                        @RequestParam(value = "sku", required = false) String sku,
                                        @RequestParam(value = "enabled", required = false) Boolean enabled) {
        return productCatalogService.search(productName, sku, enabled);
    }

    @GetMapping("/{id}")
    public ProductCatalog findById(@PathVariable Long id) {
        return productCatalogService.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found"));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProductCatalog create(@RequestBody ProductCatalog catalog) {
        return productCatalogService.create(catalog);
    }

    @PutMapping("/{id}")
    public ProductCatalog update(@PathVariable Long id, @RequestBody ProductCatalog catalog) {
        return productCatalogService.update(id, catalog)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found"));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        if (!productCatalogService.delete(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found");
        }
    }
}
