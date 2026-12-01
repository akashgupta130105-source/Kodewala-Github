package com.Detail;

import java.io.Serializable;

public class EmployeeDetail implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	public EmployeeDetail(String empId, String name) {
		super();
		this.empId = empId;
		this.name = name;
	}
	public String getEmpId() {
		return empId;
	}
	public void setEmpId(String empId) {
		this.empId = empId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	private String empId;
	private String name;

}
