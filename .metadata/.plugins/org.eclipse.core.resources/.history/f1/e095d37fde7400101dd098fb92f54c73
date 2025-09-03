package com.telsuko.model;

import javax.persistence.Cacheable;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

@Entity
@Table(name="StudentInfo")
@Cacheable
@Cache(usage=CacheConcurrencyStrategy.READ_ONLY)
public class Student {
	@Id
	@Column(name="SID")
	private Integer sid;
	
	@Column(name="SNAME")
	private String Sname;
	
	@Column(name="SCITY")
	private String Scity;

	public Student()
	{
		System.out.println("Zero param constructor for hibernate");
	}
	
	public Integer getSid() {
		return sid;
	}

	public void setSid(Integer sid) {
		this.sid = sid;
	}

	public String getSname() {
		return Sname;
	}

	public void setSname(String sname) {
		Sname = sname;
	}

	public String getScity() {
		return Scity;
	}

	public void setScity(String scity) {
		Scity = scity;
	}

	@Override
	public String toString() {
		return "Student [sid=" + sid + ", Sname=" + Sname + ", Scity=" + Scity + "]";
	}
	
}
