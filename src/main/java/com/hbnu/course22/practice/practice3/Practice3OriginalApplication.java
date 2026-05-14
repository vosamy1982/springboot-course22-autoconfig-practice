package com.hbnu.course22.practice.practice3;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 案例 3 - 起点：使用合一注解 @SpringBootApplication 的标准主类。
 *
 * 这是个**完整可运行**的程序：
 *   1. 右键运行此类的 main 方法
 *   2. 访问 http://localhost:8080/practice3/hello 应返回 "Hello from Practice 3 (original)"
 *
 * 练习目标见同包下 README.md。
 */
@SpringBootApplication
public class Practice3OriginalApplication {

    public static void main(String[] args) {
        SpringApplication.run(Practice3OriginalApplication.class, args);
    }
}
