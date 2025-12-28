package com.LibraryManagement.LibraryManagement.Model;

import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;



@Entity
@Table(name = "books") 
public class Books {
	@Id
	private int Book_ID;
	private String Book_Name;
	private int Rack_ID;
	private int Student_ID;
	private Date Issue_Date;
	public int getBook_ID() {
		return Book_ID;
	}
	public void setBook_ID(int book_ID) {
		Book_ID = book_ID;
	}
	public String getBook_Name() {
		return Book_Name;
	}
	public void setBook_Name(String book_Name) {
		Book_Name = book_Name;
	}
	public int getRack_ID() {
		return Rack_ID;
	}
	public void setRack_ID(int rack_ID) {
		Rack_ID = rack_ID;
	}
	public int getStudent_ID() {
		return Student_ID;
	}
	public void setStudent_ID(int student_ID) {
		Student_ID = student_ID;
	}
	public Date getIssue_Date() {
		return Issue_Date;
	}
	public void setIssue_Date(Date issue_Date) {
		Issue_Date = issue_Date;
	}
	public Books(int book_ID, String book_Name, int rack_ID, int student_ID, Date issue_Date) {
		super();
		Book_ID = book_ID;
		Book_Name = book_Name;
		Rack_ID = rack_ID;
		Student_ID = student_ID;
		Issue_Date = issue_Date;
	}
	public Books() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
}
