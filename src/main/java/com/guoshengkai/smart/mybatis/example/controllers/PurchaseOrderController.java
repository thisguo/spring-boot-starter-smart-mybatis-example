package com.guoshengkai.smart.mybatis.example.controllers;

import com.guoshengkai.smart.mybatis.example.entity.PurchaseOrder;
import com.guoshengkai.smart.mybatis.example.entity.enums.OrderStatus;
import com.guoshengkai.smart.mybatis.example.services.PurchaseOrderService;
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

import java.math.BigDecimal;
import java.util.List;

/**
 * 采购订单控制器，展示订单的基础 CRUD API。
 */
@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class PurchaseOrderController {

    private final PurchaseOrderService purchaseOrderService;

    @GetMapping
    public List<PurchaseOrder> listAll(@RequestParam(value = "orderNo", required = false) String orderNo,
                                       @RequestParam(value = "customerId", required = false) Long customerId,
                                       @RequestParam(value = "status", required = false) OrderStatus orderStatus,
                                       @RequestParam(value = "minTotalAmount", required = false) BigDecimal minTotalAmount,
                                       @RequestParam(value = "maxTotalAmount", required = false) BigDecimal maxTotalAmount) {
        return purchaseOrderService.search(orderNo, customerId, orderStatus, minTotalAmount, maxTotalAmount);
    }

    @GetMapping("/{id}")
    public PurchaseOrder findById(@PathVariable Long id) {
        return purchaseOrderService.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Order not found"));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PurchaseOrder create(@RequestBody PurchaseOrder order) {
        return purchaseOrderService.create(order);
    }

    @PutMapping("/{id}")
    public PurchaseOrder update(@PathVariable Long id, @RequestBody PurchaseOrder order) {
        return purchaseOrderService.update(id, order)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Order not found"));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        if (!purchaseOrderService.delete(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Order not found");
        }
    }
}
