package com.hbnu.course22.practice.practice5;

import java.time.LocalDateTime;

/**
 * 案例 5 DTO，请勿修改字段名。
 *
 * 默认 ObjectMapper 序列化此对象时，字段保留 camelCase，LocalDateTime 输出为整数数组：
 *   {"userName":"alice","registeredAt":[2026,5,14,10,30,0],"vip":true}
 *
 * 完成案例 5 后，期望输出为：
 *   {"user_name":"alice","registered_at":"2026-05-14T10:30:00","vip":true}
 */
public class User {

    private String userName;
    private LocalDateTime registeredAt;
    private boolean isVip;

    public User() {}

    public User(String userName, LocalDateTime registeredAt, boolean isVip) {
        this.userName = userName;
        this.registeredAt = registeredAt;
        this.isVip = isVip;
    }

    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }

    public LocalDateTime getRegisteredAt() { return registeredAt; }
    public void setRegisteredAt(LocalDateTime registeredAt) { this.registeredAt = registeredAt; }

    public boolean isVip() { return isVip; }
    public void setVip(boolean vip) { isVip = vip; }
}
