package com.hbnu.course22.practice.practice3.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 案例 3 演示用 Controller。本类不要改动，只用来验证你的重构版主类是否能正常扫描到 Controller。
 */
@RestController
public class Practice3HelloController {

    @GetMapping("/practice3/hello")
    public String hello() {
        return "Hello from Practice 3 (original)";
    }
}
