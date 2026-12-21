package com.LibraryManagement.LibraryManagement.Model;

public class IssueBook {
	private int studentId;
	private int bookId;
	public int getStudentId() {
		return studentId;
	}
	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}
	public int getBookId() {
		return bookId;
	}
	public void setBookId(int bookId) {
		this.bookId = bookId;
	}
	public IssueBook(int studentId, int bookId) {
		super();
		this.studentId = studentId;
		this.bookId = bookId;
	}
	public IssueBook() {
		super();
		// TODO Auto-generated constructor stub
	}
	
		}
