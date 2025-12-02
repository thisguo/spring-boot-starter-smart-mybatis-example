package com.guoshengkai.smart.mybatis.example.controllers;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * 负责渲染演示页面，展示 Smart MyBatis 的 CRUD 页面和代码片段。
 */
@Controller
@AllArgsConstructor
public class DemoPageController {

    private final ResourceLoader resourceLoader;

    @GetMapping({"/", "/demo"})
    public String dashboard(Model model) {
        model.addAttribute("codeSamples", loadSamples());
        return "demo/dashboard";
    }

    private Map<String, CodeSample> loadSamples() {
        Map<String, CodeSample> samples = new LinkedHashMap<>();
        samples.put("customers", buildSample("CustomerAccountService#search", "snippets/customer-service.txt"));
        samples.put("products", buildSample("ProductCatalogService#search", "snippets/product-service.txt"));
        samples.put("orders", buildSample("PurchaseOrderService#search", "snippets/purchase-order-service.txt"));
        return samples;
    }

    private CodeSample buildSample(String title, String resourcePath) {
        String content = readResource(resourcePath);
        return new CodeSample(title, content);
    }

    private String readResource(String resourcePath) {
        Resource resource = resourceLoader.getResource("classpath:" + resourcePath);
        if (!resource.exists()) {
            return "Resource not found: " + resourcePath;
        }
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(resource.getInputStream(), StandardCharsets.UTF_8))) {
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                sb.append(line).append(System.lineSeparator());
            }
            return sb.toString();
        } catch (IOException e) {
            return "Failed to load " + resourcePath + ": " + e.getMessage();
        }
    }

    @Getter
    @AllArgsConstructor
    public static class CodeSample {
        private final String title;
        private final String content;
    }
}
