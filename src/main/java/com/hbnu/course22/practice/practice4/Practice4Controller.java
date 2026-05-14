package com.hbnu.course22.practice.practice4;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 案例 4 Controller —— 已写好，不要修改。
 *
 * 它通过 required=false 注入 MetricsCollector：
 *   - 如果你的 @ConditionalOnProperty 配置正确，开关 true 时本字段非 null
 *   - 开关 false 或缺失时本字段为 null
 */
@RestController
public class Practice4Controller {

    @Autowired(required = false)
    private MetricsCollector metricsCollector;

    @GetMapping("/practice4/metrics")
    public String metrics() {
        if (metricsCollector == null) {
            return "MetricsCollector 未激活：myapp.metrics.enabled != true，@ConditionalOnProperty 不满足";
        }
        return metricsCollector.collect();
    }
}
