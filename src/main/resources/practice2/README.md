# 案例 2：starter 依赖管理观察题

> 知识点对应：课件22-1 § 3.3 「starter 机制：依赖管理革命」+ § 3.4「内嵌 Tomcat：jar 即应用」

## 练习要求

本题不写代码，全程是**观察 + 资料调研**。你要把 Maven 依赖树和 jar 包结构作为"证据"，回答 4 道客观题。

### 步骤 1：生成依赖树

在 **本工程根目录**（不是这个 practice2/ 子目录）执行：

```bash
mvn dependency:tree
```

或者写到文件方便查看：

```bash
mvn dependency:tree -DoutputFile=dep-tree.txt
```

### 步骤 2：打 fat jar 并查看内部结构

```bash
mvn clean package
```

生成 `target/springboot-course22-autoconfig-practice-1.0.0.jar`。用解压软件（或 `jar tf target/*.jar`）查看 jar 内部。

### 步骤 3：定位 AutoConfiguration.imports

在你的 Maven 本地仓库下找到：

```
~/.m2/repository/org/springframework/boot/spring-boot-autoconfigure/3.3.5/spring-boot-autoconfigure-3.3.5.jar
```

解压它，定位到：

```
META-INF/spring/org.springframework.boot.autoconfigure.AutoConfiguration.imports
```

### 步骤 4：填写 observations.txt

把本目录下 `observations.template.txt` **复制**为 `observations.txt`，填空回答 4 道问题。

## 验证标准

- `observations.txt` 中 4 道题全部有非空答案，且答案与你的依赖树/jar 内容一致
- 不要直接抄网上的版本号，必须以你本机实际拉到的依赖为准
