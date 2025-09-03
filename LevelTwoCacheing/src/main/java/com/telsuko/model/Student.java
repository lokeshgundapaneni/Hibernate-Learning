package com.telsuko.model;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "StudentInfo")
public class Student {
	public Student()
	{
		System.out.println("Zero parameter for the hibernate");
	}
	
	@Id
	private Integer Sid;
	private String Sname;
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
