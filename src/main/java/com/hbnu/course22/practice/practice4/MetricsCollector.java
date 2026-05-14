package com.hbnu.course22.practice.practice4;

import org.springframework.stereotype.Service;

/**
 * 案例 4 待补全 Bean。
 *
 * TODO 案例4 任务（详见同包下 README.md）：
 *   在类上加一个 @ConditionalOnProperty 注解，让本 Bean 仅在
 *   application.yml 中 myapp.metrics.enabled=true 时被注册。
 *
 *   要求：matchIfMissing 设为 false（配置缺失时默认不生效）。
 *
 * 完成后可通过修改 application.yml 验证：true 时 Controller 注入到 Bean；false 或缺失时注入到 null。
 */
@Service
public class MetricsCollector {

    public String collect() {
        return "MetricsCollector 已激活，正在采集运行时指标...";
    }
}
