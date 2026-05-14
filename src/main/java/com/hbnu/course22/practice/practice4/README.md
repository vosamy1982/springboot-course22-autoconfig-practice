# 案例 4：@ConditionalOnProperty 开关（TODO 填空题）

> 知识点对应：课件22-2 § 3.4 「@Conditional 家族 - @ConditionalOnProperty」

## 练习要求

1. 打开 `MetricsCollector.java`，在类上加 `@ConditionalOnProperty` 注解：
   - 控制属性：`myapp.metrics.enabled`
   - 期望值：`true`
   - 缺失时是否匹配：`false`
2. 启动 `PracticeApplication`（工程根包下）
3. 修改 `src/main/resources/application.yml` 中 `myapp.metrics.enabled` 的值，分别测试 `true` / `false` / 完全删除该配置三种情况
4. 每次重启后访问 `http://localhost:8080/practice4/metrics`，观察输出变化

## 验证标准

| application.yml 配置 | 期望响应 |
|---|---|
| `myapp.metrics.enabled: true` | `MetricsCollector 已激活，正在采集运行时指标...` |
| `myapp.metrics.enabled: false` | `MetricsCollector 未激活：myapp.metrics.enabled != true，@ConditionalOnProperty 不满足` |
| 不配置该 key | 同上（matchIfMissing=false 决定的） |

## 进阶观察

在 `application.yml` 中保留 `debug: true`，启动时控制台会打印 `CONDITIONS EVALUATION REPORT`。
搜 `MetricsCollector` 看 Positive 或 Negative matches，应当与你的实际配置吻合。

## 提示

- 注解全限定名：`org.springframework.boot.autoconfigure.condition.ConditionalOnProperty`
- 不要在 Controller 上加这个注解，否则整个 Web 入口也会失效
- 不要修改 `Practice4Controller.java`
