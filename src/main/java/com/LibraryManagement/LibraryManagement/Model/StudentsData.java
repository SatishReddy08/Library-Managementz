package com.LibraryManagement.LibraryManagement.Model;

public class StudentsData {
	private int student_Id;
	private String student_Name;
	private String email;
	private String course;
	private int year;
	public int getStudent_Id() {
		return student_Id;
	}
	public void setStudent_Id(int student_Id) {
		this.student_Id = student_Id;
	}
	public String getStudent_Name() {
		return student_Name;
	}
	public void setStudent_Name(String student_Name) {
		this.student_Name = student_Name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getCourse() {
		return course;
	}
	public void setCourse(String course) {
		this.course = course;
	}
	public int getYear() {
		return year;
	}
	public void setYear(int year) {
		this.year = year;
	}
	public StudentsData(int student_Id, String student_Name, String email, String course, int year) {
		super();
		this.student_Id = student_Id;
		this.student_Name = student_Name;
		this.email = email;
		this.course = course;
		this.year = year;
	}
	public StudentsData() {
		super();
		// TODO Auto-generated constructor stub
	}
	

}
