package com.university.model;

public class User {
    private int id;
    private String username;
    private String password;
    private int loginAttempts;
    private boolean locked;

    public User() {}

    public User(String username, String password) {
        this.username = username;
        this.password = password;
        this.loginAttempts = 0;
        this.locked = false;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public int getLoginAttempts() {
        return loginAttempts;
    }

    public void setLoginAttempts(int loginAttempts) {
        this.loginAttempts = loginAttempts;
    }

    public boolean isLocked() {
        return locked;
    }

    public void setLocked(boolean locked) {
        this.locked = locked;
    }

    @Override
    public String toString() {
        return String.format("用户 [ID=%d, 用户名=%s, 锁定状态=%s]",
                id, username, locked ? "已锁定" : "正常");
    }
}