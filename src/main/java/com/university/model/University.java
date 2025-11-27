package com.university.model;

public class University {
    private int id;
    private String name;
    private String code;
    private String department;
    private String location;
    private String level;
    private String remark;

    public University() {}

    public University(String name, String code, String department, String location, String level, String remark) {
        this.name = name;
        this.code = code;
        this.department = department;
        this.location = location;
        this.level = level;
        this.remark = remark;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    @Override
    public String toString() {
        return String.format("大学信息 [ID=%d, 名称=%s, 标识码=%s, 主管部门=%s, 所在地=%s, 办学层次=%s, 备注=%s]",
                id, name, code, department, location, level, remark);
    }
}