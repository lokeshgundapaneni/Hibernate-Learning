// In Student1.java
package com.telsuko.model;

import jakarta.persistence.*;

@Entity
@Table(name = "StudentInfo")
public class Student1 {
    public Student1() {
        System.out.println("Zero parameter constructor for Hibernate");
    }

    @Id
    @Column(name = "SID")
    private Integer Sid;

    @Column(name = "SNAME")
    private String Sname;

    @Column(name = "SCITY")
    private String scity;

    // Getters and Setters
    public Integer getSid() { return Sid; }
    public void setSid(Integer sid) { this.Sid = sid; }

    public String getSname() { return Sname; }
    public void setSname(String sname) { this.Sname = sname; }

    public String getScity() { return scity; }
    public void setScity(String scity) { this.scity = scity; }

    @Override
    public String toString() {
        return "Student1 [Sid=" + Sid + ", Sname=" + Sname + ", scity=" + scity + "]";
    }
}

