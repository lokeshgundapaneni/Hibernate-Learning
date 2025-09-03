package com.telsuko.model;

import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;

@Entity
public class Student {
	@Id
	 @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer Sid;
	
	private String Sname;
	
	private String Scity;
	@ManyToMany(cascade=CascadeType.ALL)
	private Set<Courses> Cousrselist;

	public Integer getSid() {
		return Sid;
	}

	public void setSid(Integer sid) {
		Sid = sid;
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

	public Set<Courses> getCousrselist() {
		return Cousrselist;
	}

	public void setCousrselist(Set<Courses> cousrselist) {
		Cousrselist = cousrselist;
	}

	@Override
	public String toString() {
		return "Student [Sid=" + Sid + ", Sname=" + Sname + ", Scity=" + Scity + ", Cousrselist=" + Cousrselist + "]";
	}
	
	
}
