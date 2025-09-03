package com.telsuko.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;

@Entity
@Table(name="EmployeeInfo")
public class Employee {
	public Employee()
	{
		System.out.println("Zero parameter for the hibernate");
	}
	
	@Id
	@Column(name="EID")
	private Integer eid;
	@Column(name="ENAME")
	private String eName;
	@Transient
	@Column(name="ECITY")
	private String eCity;
	@Column(name="EAGE")
	private Integer eage;
	
	public Integer getEid() {
		return eid;
	}
	public void setEid(Integer eid) {
		this.eid = eid;
	}
	public String geteName() {
		return eName;
	}
	public void seteName(String eName) {
		this.eName = eName;
	}
	public String geteCity() {
		return eCity;
	}
	public void seteCity(String eCity) {
		this.eCity = eCity;
	}
	public Integer getEage() {
		return eage;
	}
	public void setEage(Integer eage) {
		this.eage = eage;
	}
	@Override
	public String toString() {
		return "Employee [eid=" + eid + ", eName=" + eName + ", eCity=" + eCity + ", eage=" + eage + "]";
	}
	
	
}
