# 案例 5：自定义 ObjectMapper 覆盖默认 Bean（从零编写题）

> 知识点对应：课件22-2 § 3.4 「@ConditionalOnMissingBean - 用户友好的最佳实践」

## 起点：观察默认行为

1. 启动 `PracticeApplication`
2. 访问 `http://localhost:8080/practice5/user`
3. 你会看到类似这样的响应（**这是 Spring Boot 默认 ObjectMapper 的输出**）：
   ```json
   {"userName":"alice","registeredAt":[2026,5,14,10,30,0],"vip":true}
   ```

## 练习要求

在 `com.hbnu.course22.practice.practice5` 子包下**新建**一个类 `JacksonConfig`（位置自由，建议建一个 `config/` 子包），要求：

1. 类上加 `@Configuration`
2. 类内定义一个 `@Bean public ObjectMapper objectMapper()` 方法
3. 该 ObjectMapper 必须：
   - 使用 `SNAKE_CASE` 命名策略（来自 `PropertyNamingStrategies`）
   - 注册 `JavaTimeModule`（来自 `jackson-datatype-jsr310`）
   - 禁用 `WRITE_DATES_AS_TIMESTAMPS`（让 LocalDateTime 输出为 ISO 字符串而非时间戳）

## 验证标准

完成后重启 `PracticeApplication`，访问同一端点应输出：

```json
{"user_name":"alice","registered_at":"2026-05-14T10:30:00","vip":true}
```

3 个变化：
- `userName` → `user_name`（snake_case）
- `registeredAt` → `registered_at`
- 时间值 → ISO 字符串

## 工作原理（理解后再做）

JacksonAutoConfiguration 内部的 `@Bean ObjectMapper` 上标了 `@ConditionalOnMissingBean`。
你定义的自己的 ObjectMapper Bean 一旦进入容器，自动配置类的默认 Bean 就**退让**——
课件22-2 § 3.4 「约定优于配置但不剥夺自定义权」的实操体现。

## 依赖说明

`spring-boot-starter-web` 已经间接引入了 `jackson-databind` 和 `jackson-datatype-jsr310`，
你**不需要**额外加任何 Maven 依赖。
