package com.guoshengkai.smart.mybatis.example.controllers;

import com.guoshengkai.smart.mybatis.example.entity.CustomerAccount;
import com.guoshengkai.smart.mybatis.example.entity.enums.CustomerStatus;
import com.guoshengkai.smart.mybatis.example.services.CustomerAccountService;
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
 * 客户账户的 REST 控制器，暴露最常见的 CRUD 接口以便联调。
 */
@RestController
@RequestMapping("/api/customers")
@RequiredArgsConstructor
public class CustomerAccountController {

    private final CustomerAccountService customerAccountService;

    @GetMapping
    public List<CustomerAccount> listAll(@RequestParam(value = "displayName", required = false) String displayName,
                                         @RequestParam(value = "email", required = false) String email,
                                         @RequestParam(value = "status", required = false) CustomerStatus status) {
        return customerAccountService.search(displayName, email, status);
    }

    @GetMapping("/{id}")
    public CustomerAccount findById(@PathVariable Long id) {
        return customerAccountService.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer not found"));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CustomerAccount create(@RequestBody CustomerAccount account) {
        return customerAccountService.create(account);
    }

    @PutMapping("/{id}")
    public CustomerAccount update(@PathVariable Long id, @RequestBody CustomerAccount account) {
        return customerAccountService.update(id, account)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer not found"));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        boolean deleted = customerAccountService.delete(id);
        if (!deleted) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer not found");
        }
    }
}
