# 案例 3：@SpringBootApplication 三注解拆解（重构题）

> 知识点对应：课件22-2 § 3.2 「@SpringBootApplication 拆开看」

## 起点

`Practice3OriginalApplication` 是一个**完整可运行**的标准 SB 主类。
请先运行它：

```text
启动 Practice3OriginalApplication.main
访问 http://localhost:8080/practice3/hello → "Hello from Practice 3 (original)"
```

确认起点可运行后再开始重构。

## 练习要求

1. 在本包（`com.hbnu.course22.practice.practice3`）下**新建**一个主类 `Practice3SplitApplication`
2. 这个新主类的**功能必须与 `Practice3OriginalApplication` 完全等价**，但是：
   - **不允许使用 `@SpringBootApplication`** 注解
   - 必须使用 `@SpringBootApplication` 的**三个组合注解**手动等价替代
3. 停掉原版主类，启动你的新主类，访问 `/practice3/hello` 仍然能返回原样字符串
4. 在新主类的 Javadoc 中，用一句话说明你用了哪三个注解、它们各自负责什么

## 验证标准

- `Practice3SplitApplication` 启动后控制台日志含 `Tomcat initialized with port 8080`
- 访问 `/practice3/hello` 返回 `Hello from Practice 3 (original)`（与原版一致）
- `Practice3SplitApplication` 文件中找不到 `@SpringBootApplication` 字面量

## 提示

- 课件22-2 § 3.2 「三个组合注解」一节给出了完整答案的语义解释
- 注意 `@ComponentScan` 需要指定 `basePackages`，否则可能扫不到本包下的 Controller
- 不要修改 `Practice3OriginalApplication` 和 `Practice3HelloController`
