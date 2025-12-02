package com.guoshengkai.smart.mybatis.example.services;

import com.guoshengkai.smart.mybatis.example.entity.PurchaseOrder;
import com.guoshengkai.smart.mybatis.example.entity.enums.OrderStatus;
import com.guoshengkai.smart.mybatis.example.mappers.PurchaseOrderMapper;
import ink.icoding.smartmybatis.entity.expression.Where;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

/**
 * 销售订单的服务层，演示 Smart MyBatis 与业务逻辑的组合方式。
 */
@Service
@RequiredArgsConstructor
public class PurchaseOrderService {

    private final PurchaseOrderMapper purchaseOrderMapper;

    @Transactional(readOnly = true)
    public List<PurchaseOrder> listAll() {
        return search(null, null, null, null, null);
    }

    @Transactional(readOnly = true)
    public List<PurchaseOrder> search(String orderNo,
                                      Long customerId,
                                      OrderStatus orderStatus,
                                      BigDecimal minTotalAmount,
                                      BigDecimal maxTotalAmount) {
        Where where = Where.where()
                .ifAnd(PurchaseOrder::getOrderNo).like(blankToNull(orderNo))
                .ifAnd(PurchaseOrder::getCustomerId).eq(customerId)
                .ifAnd(PurchaseOrder::getOrderStatus).eq(orderStatus)
                .ifAnd(PurchaseOrder::getTotalAmount).gte(minTotalAmount)
                .ifAnd(PurchaseOrder::getTotalAmount).lte(maxTotalAmount);
        return purchaseOrderMapper.select(where);
    }

    @Transactional(readOnly = true)
    public Optional<PurchaseOrder> findById(Long id) {
        return Optional.ofNullable(purchaseOrderMapper.selectById(id));
    }

    @Transactional
    public PurchaseOrder create(PurchaseOrder order) {
        if (order.getOrderStatus() == null) {
            order.setOrderStatus(OrderStatus.CREATED);
        }
        purchaseOrderMapper.insert(order);
        return order;
    }

    @Transactional
    public Optional<PurchaseOrder> update(Long id, PurchaseOrder order) {
        order.setId(id);
        int affected = purchaseOrderMapper.updateById(order);
        if (affected == 0) {
            return Optional.empty();
        }
        return Optional.ofNullable(purchaseOrderMapper.selectById(id));
    }

    @Transactional
    public boolean delete(Long id) {
        return purchaseOrderMapper.deleteById(id) > 0;
    }

    private String blankToNull(String value) {
        return (value == null || value.isBlank()) ? null : value;
    }
}
