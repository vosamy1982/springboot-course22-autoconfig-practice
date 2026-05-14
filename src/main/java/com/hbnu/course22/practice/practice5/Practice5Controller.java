package com.hbnu.course22.practice.practice5;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

/**
 * 案例 5 Controller —— 已写好，不要修改。
 *
 * 启动 PracticeApplication 后访问 http://localhost:8080/practice5/user，
 * 观察默认 JSON 输出，然后按 README 要求新建 JacksonConfig 配置类后再次观察。
 */
@RestController
public class Practice5Controller {

    @GetMapping("/practice5/user")
    public User sample() {
        return new User("alice", LocalDateTime.of(2026, 5, 14, 10, 30), true);
    }
}
