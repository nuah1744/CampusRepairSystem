package com.repair.entity;
public class User {
    private Integer id;
    private String sno;
    private String name;
    private String password;
    private String role; // student/teacher
    private Integer status; // 1-正常 0-禁用

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getSno() { return sno; }
    public void setSno(String sno) { this.sno = sno; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
    public Integer getStatus() { return status; }
    public void setStatus(Integer status) { this.status = status; }
}