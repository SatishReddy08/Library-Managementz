package com.LibraryManagement.LibraryManagement.Model;

public class BookItems {
	private String Book_Name;
	private String Department;
	public String getBook_Name() {
		return Book_Name;
	}
	public void setBook_Name(String book_Name) {
		Book_Name = book_Name;
	}
	public String getDepartment() {
		return Department;
	}
	public void setDepartment(String department) {
		Department = department;
	}
	public BookItems(String book_Name, String department) {
		super();
		Book_Name = book_Name;
		Department = department;
	}
	public BookItems() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
}
