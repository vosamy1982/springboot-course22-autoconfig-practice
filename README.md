# 课件22 Spring Boot 起步与自动配置原理 - 学生练习工程

本工程配套课件22 两个课时，共 **5 个练习**。每个练习有独立 README，请按顺序完成。

## 案例索引

| 序号 | 主题 | 形式 | 入口 |
|---|---|---|---|
| 1 | 从零搭建 Spring Boot 最小 Web 工程 | 从零编写 | [`practice1-bootstrap/README.md`](practice1-bootstrap/README.md) |
| 2 | starter 依赖管理观察题 | 观察+填空 | [`src/main/resources/practice2/README.md`](src/main/resources/practice2/README.md) |
| 3 | @SpringBootApplication 三注解拆解 | 重构 | [`src/main/java/com/hbnu/course22/practice/practice3/README.md`](src/main/java/com/hbnu/course22/practice/practice3/README.md) |
| 4 | @ConditionalOnProperty 开关 | TODO 填空 | [`src/main/java/com/hbnu/course22/practice/practice4/README.md`](src/main/java/com/hbnu/course22/practice/practice4/README.md) |
| 5 | 自定义 ObjectMapper 覆盖默认 Bean | 从零编写 | [`src/main/java/com/hbnu/course22/practice/practice5/README.md`](src/main/java/com/hbnu/course22/practice/practice5/README.md) |

## 启动方式速查

| 案例 | 启动方式 |
|---|---|
| 1 | 进入 `practice1-bootstrap/`，按 README 改名 `.todo` → `.java`，然后在该子目录执行 `mvn spring-boot:run` |
| 2 | 不需要启动，在工程根目录执行 `mvn dependency:tree` 完成 |
| 3 | 运行 `com.hbnu.course22.practice.practice3.Practice3OriginalApplication` —— 完成重构后改运行 `Practice3SplitApplication` |
| 4 + 5 | 运行 `com.hbnu.course22.practice.PracticeApplication`（主工程主类，只扫 practice4 + practice5 包） |

## 工程构建

主工程必须**始终可编译**（`mvn compile` 通过），即使 5 个练习一题没做。
- 案例 1 的骨架文件用 `.todo` 扩展名，Maven 不会编译
- 案例 4/5 的骨架是合法 Java 代码（功能未完成但语法合法）
- 案例 3 的原版主类可直接运行

完成任何一题都不会破坏其他题的代码或资源。
