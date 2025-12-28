package com.LibraryManagement.LibraryManagement.Model;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class Racks {
	@Id
	private int R_ID;
	private String Department;
	public int getR_ID() {
		return R_ID;
	}
	public void setR_ID(int r_ID) {
		R_ID = r_ID;
	}
	public String getDepartment() {
		return Department;
	}
	public void setDepartment(String department) {
		Department = department;
	}
	public Racks(int r_ID, String department) {
		super();
		R_ID = r_ID;
		Department = department;
	}
	public Racks() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	

}
