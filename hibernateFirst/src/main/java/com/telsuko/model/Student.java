package com.telsuko.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="StudentInfo")
public class Student {
	public Student()
	{
		System.out.println("Zero parameter for the hibernate");
	}
	
	@Id
	@Column(name="SID")
	private Integer Sid;
	
	@Column(name="SNAME")
	private String Sname;
	
	@Column(name="SCITY")
	private String scity;

	@Override
	public String toString() {
		return "Student [Sid=" + Sid + ", Sname=" + Sname + ", scity=" + scity + "]";
	}

	public Integer getSid() {
		return Sid;
	}

	public void setSid(Integer Sid) {
		this.Sid = Sid;
	}

	public String getSname() {
		return Sname;
	}

	public void setSname(String sname) {
		this.Sname = sname;
	}

	public String getScity() {
		return scity;
	}

	public void setScity(String scity) {
		this.scity = scity;
	}
	
}
