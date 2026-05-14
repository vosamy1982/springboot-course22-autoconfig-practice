package com.hbnu.course22.practice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 学生练习工程主入口 —— 仅用于运行 案例4 + 案例5。
 *
 * 通过 scanBasePackages 限定扫描范围，避免扫到 case 3 的独立主类（com.hbnu.course22.practice.practice3）。
 *
 * 案例对应启动方式：
 *   - 案例 1：进入 practice1-bootstrap/ 目录，按 README 从零搭建后单独启动
 *   - 案例 2：不需要启动，按 src/main/resources/practice2/README.md 执行 mvn 命令
 *   - 案例 3：单独运行 com.hbnu.course22.practice.practice3.Practice3OriginalApplication
 *   - 案例 4 + 5：运行本类（PracticeApplication）
 */
@SpringBootApplication(scanBasePackages = {
        "com.hbnu.course22.practice.practice4",
        "com.hbnu.course22.practice.practice5"
})
public class PracticeApplication {

    public static void main(String[] args) {
        SpringApplication.run(PracticeApplication.class, args);
    }
}
