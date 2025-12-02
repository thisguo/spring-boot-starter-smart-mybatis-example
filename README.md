# Spring Boot Starter Smart MyBatis Example

一个基于 Spring Boot 3 + Smart MyBatis 的演示项目，展示如何结合注解实体、DSL 查询、Thymeleaf 演示页面来快速体验 Smart MyBatis 在真实业务中的用法。仓库包含客户、商品、订单三套典型 CRUD 场景，并提供前端交互页面与后台示例代码片段。

![Demo Preview](doc/example.png)

## ✨ 功能亮点
- **Smart MyBatis 实体建模**：实体继承 `PO` 并使用 `@TableField`、`@ID` 等注解映射枚举、JSON、日期等常见类型。
- **DSL 条件查询**：服务层大量使用 `Where.where().ifAnd(...)` 构建动态条件，支持多字段组合过滤与枚举匹配。
- **REST + Thymeleaf 演示页**：后端提供 `/api/customers|products|orders` 接口；Thymeleaf 页面提供侧边菜单、表格列表、筛选与新增/编辑弹窗，实时调用 REST 接口。
- **代码示例同步展示**：页面底部展示与当前模块关联的后台代码片段，便于演示 Smart MyBatis 的写法。
- **模块化目录结构**：`entity`、`mappers`、`services`、`controllers`、`templates` 清晰分层，方便扩展测试案例。

## 🧱 项目结构
```
src/main/java/com/guoshengkai/smart/mybatis/example
├── entity             # 演示实体与枚举
├── mappers            # 继承 SmartMapper 的 Mapper 接口
├── services           # 含 DSL 查询的业务服务
├── controllers        # REST API + Thymeleaf 控制器
└── SpringBootStarterSmartMybatisExampleApplication.java
src/main/resources
├── application.yaml
├── templates/demo     # Thymeleaf 页面
└── snippets           # 页面展示用的代码片段
```

## 🚀 快速开始
1. **运行数据库**：示例默认使用 `application.yaml` 中的配置，确保本地 MySQL 环境匹配或自行调整。
2. **启动应用**
   ```bash
   ./mvnw spring-boot:run -Dspring-boot.run.profiles=local
   ```
3. **访问演示页面**：浏览器打开 [http://localhost:8080/](http://localhost:8080/)。
4. **体验功能**：
   - 侧边栏切换客户 / 商品 / 订单列表
   - 列表页点击“筛选”弹出 DSL 条件对话框
   - “新增 / 编辑”使用模态框提交数据，调用 REST 接口
   - 页尾同步展示后台服务的代码片段

> **提示**：若修改了数据源或 DSL 查询，可执行 `./mvnw clean verify -DskipTests=false` 验证依赖是否正确下载并确保编译通过。

## 🧠 核心代码示例
- **客户 DSL 查询**：`CustomerAccountService#search` 使用 `ifAnd` 链式条件和枚举 `CustomerStatus`。
- **订单金额区间过滤**：`PurchaseOrderService#search` 支持金额区间、状态、客户 ID 等组合过滤。
- **商品布尔过滤**：`ProductCatalogService#search` 通过 `ifAnd(...).eq(enabled)` 展示布尔字段的条件过滤。

## 📷 预览
详情可见上方截图（`doc/example.png`）。页面采用左侧菜单 + 右侧内容的布局，配有暗色渐变 sidebar、表格列表、模态交互以及代码展示卡片，适合作为内部培训或技术分享的示例。

## 📝 开发说明
- Java 17，Spring Boot 3.5.x
- Smart MyBatis Starter `ink.icoding:spring-boot-starter-smart-mybatis:1.0.7`
- Maven Wrapper 已包含，可直接运行 `./mvnw`

欢迎在此基础上扩展更多实体、Mapper、测试用例或接入真实数据源，进一步体验 Smart MyBatis 的灵活能力。
