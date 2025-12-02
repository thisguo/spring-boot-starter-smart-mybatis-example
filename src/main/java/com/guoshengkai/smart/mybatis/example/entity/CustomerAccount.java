package com.guoshengkai.smart.mybatis.example.entity;

import com.guoshengkai.smart.mybatis.example.entity.enums.CustomerStatus;
import ink.icoding.smartmybatis.entity.po.PO;
import ink.icoding.smartmybatis.entity.po.enums.ID;
import ink.icoding.smartmybatis.entity.po.enums.TableField;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

/**
 * 演示用的客户账户实体，映射 example_customer_account 表。
 */
@Getter
@Setter
public class CustomerAccount extends PO {

    @ID
    private Long id;

    @TableField(description = "昵称", length = 64)
    private String displayName;

    @TableField(description = "邮箱", length = 128)
    private String email;

    @TableField(description = "手机号", length = 32)
    private String phoneNumber;

    @TableField(description = "账户状态", columnType = "varchar(16)")
    private CustomerStatus status;

    @TableField(description = "注册时间", columnType = "datetime")
    private Date createdAt;

    @TableField(description = "最近更新时间", columnType = "datetime")
    private Date updatedAt;
}
