package com.telsuko.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;

@Entity
@Table(name = "student_info")
public class student {

    @Id
    private int sid;

    @Column(length = 50)
    private String sname;

    @Column(length = 50)
    private String scity;

    @Lob
    @Column(columnDefinition = "LONGBLOB")
    private byte[] image;

    @Lob
    @Column(columnDefinition = "LONGTEXT")
    private char[] text;

    // Getters and Setters
    public int getSid() {
        return sid;
    }
    public void setSid(int sid) {
        this.sid = sid;
    }

    public String getSname() {
        return sname;
    }
    public void setSname(String sname) {
        this.sname = sname;
    }

    public String getScity() {
        return scity;
    }
    public void setScity(String scity) {
        this.scity = scity;
    }

    public byte[] getImage() {
        return image;
    }
    public void setImage(byte[] image) {
        this.image = image;
    }

    public char[] getText() {
        return text;
    }
    public void setText(char[] text) {
        this.text = text;
    }

    @Override
    public String toString() {
        return "student [sid=" + sid + ", sname=" + sname + ", scity=" + scity + "]";
    }
}
