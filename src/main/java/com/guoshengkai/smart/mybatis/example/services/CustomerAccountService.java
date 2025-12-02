package com.guoshengkai.smart.mybatis.example.services;

import com.guoshengkai.smart.mybatis.example.entity.CustomerAccount;
import com.guoshengkai.smart.mybatis.example.entity.enums.CustomerStatus;
import com.guoshengkai.smart.mybatis.example.mappers.CustomerAccountMapper;
import ink.icoding.smartmybatis.entity.expression.Where;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * 提供客户账户相关的增删改查能力，演示 Smart MyBatis 与 Service 的协作。
 */
@Service
@RequiredArgsConstructor
public class CustomerAccountService {

    private final CustomerAccountMapper customerAccountMapper;

    @Transactional(readOnly = true)
    public List<CustomerAccount> listAll() {
        return search(null, null, null);
    }

    @Transactional(readOnly = true)
    public List<CustomerAccount> search(String displayName, String email, CustomerStatus status) {
        Where where = Where.where()
                .ifAnd(CustomerAccount::getDisplayName).like(blankToNull(displayName))
                .ifAnd(CustomerAccount::getEmail).like(blankToNull(email))
                .ifAnd(CustomerAccount::getStatus).eq(status);
        return customerAccountMapper.select(where);
    }

    @Transactional(readOnly = true)
    public Optional<CustomerAccount> findById(Long id) {
        return Optional.ofNullable(customerAccountMapper.selectById(id));
    }

    @Transactional
    public CustomerAccount create(CustomerAccount account) {
        if (account.getStatus() == null) {
            account.setStatus(CustomerStatus.ACTIVE);
        }
        customerAccountMapper.insert(account);
        return account;
    }

    @Transactional
    public Optional<CustomerAccount> update(Long id, CustomerAccount update) {
        update.setId(id);
        int affected = customerAccountMapper.updateById(update);
        if (affected == 0) {
            return Optional.empty();
        }
        return Optional.ofNullable(customerAccountMapper.selectById(id));
    }

    @Transactional
    public boolean delete(Long id) {
        return customerAccountMapper.deleteById(id) > 0;
    }

    private String blankToNull(String value) {
        return (value == null || value.isBlank()) ? null : value;
    }
}
