package com.LibraryManagement.LibraryManagement.Model;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class Racks {
	@Id
	private int Rack_ID;
	private String Department;
	public int getRack_ID() {
		return Rack_ID;
	}
	public void setRack_ID(int rack_ID) {
		Rack_ID = rack_ID;
	}
	public String getDepartment() {
		return Department;
	}
	public void setDepartment(String department) {
		Department = department;
	}
	public Racks(int rack_ID, String department) {
		super();
		Rack_ID = rack_ID;
		Department = department;
	}
	public Racks() {
		super();
		// TODO Auto-generated constructor stub
	}

}
