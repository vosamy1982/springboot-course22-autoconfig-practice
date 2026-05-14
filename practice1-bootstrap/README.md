# 案例 1：从零搭建 Spring Boot 最小 Web 工程

> 知识点对应：课件22-1 § 3.2 「第一个 Spring Boot 项目：5 分钟跑通」

## 练习要求

按以下步骤，把本目录变成一个**独立可运行的 Spring Boot Web 工程**：

1. 把 `pom.xml.template` 改名为 `pom.xml`，并补全 TODO 标记的依赖配置
2. 把 `src/main/java/com/hbnu/course22/practice/practice1/Practice1Application.java.todo` 改名为 `.java`，并补全 main 方法
3. 把 `src/main/java/com/hbnu/course22/practice/practice1/controller/HelloController.java.todo` 改名为 `.java`，并补全一个返回 "Hello, Practice 1!" 的 GET 接口，路径 `/hello`
4. 用 `mvn spring-boot:run` 启动，浏览器访问 `http://localhost:8081/hello` 验证
5. 用 `mvn clean package` 打 fat jar，然后 `java -jar target/practice1-bootstrap-1.0.0.jar` 再次验证

## 验证标准

- `mvn package` 必须通过
- `java -jar` 启动后启动日志中能看到 `Tomcat initialized with port 8081`
- 浏览器访问 `/hello` 返回 `Hello, Practice 1!`

## 提示

- 端口 `8081` 通过 `src/main/resources/application.yml` 配置（你需要自己新建这个文件）
- 主类必须放在最外层包（与 controller 包平级或更外），否则 @ComponentScan 扫不到 Controller
- 父 POM 选 `spring-boot-starter-parent:3.3.5`
- 不要把答案写在主工程的 src 下，仅在 practice1-bootstrap/ 内部完成

## 注意

本目录**不是** Maven 子模块，与主工程 (`springboot-course22-autoconfig-practice`) 独立。
主工程的 `mvn compile` 不会编译本目录下的内容；你的 `.todo` 文件改名为 `.java` 之前，主工程构建不会失败。
