package com.telsuko.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name="studentinfo")
public class Student {
	@Id
	@GeneratedValue(generator="my_seq",strategy=GenerationType.IDENTITY)
	@SequenceGenerator(name="my_seq",initialValue=100,allocationSize=1)
	@Column(name="SID")
	private Integer Sid;
	@Column(name="SNAME")
	private String Sname;
	@Column(name="SCITY")
	private String Scity;
	
	@Override
	public String toString() {
		return "Student [Sid=" + Sid + ", Sname=" + Sname + ", Scity=" + Scity + "]";
	}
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
}
