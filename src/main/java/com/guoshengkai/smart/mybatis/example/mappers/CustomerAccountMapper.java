package com.guoshengkai.smart.mybatis.example.mappers;

import com.guoshengkai.smart.mybatis.example.entity.CustomerAccount;
import ink.icoding.smartmybatis.mapper.base.SmartMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * 演示用的客户账户 Mapper，映射 example_customer_account 表。
 * @author guoshengkai
 */
@Mapper
public interface CustomerAccountMapper extends SmartMapper<CustomerAccount> {
}
