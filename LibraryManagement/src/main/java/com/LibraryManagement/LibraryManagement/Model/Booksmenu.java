package com.LibraryManagement.LibraryManagement.Model;

public class Booksmenu {
	private int Book_ID;
	private String Book_Name;
	private int Rack_ID;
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
	public Booksmenu() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Booksmenu(int book_ID, String book_Name, int rack_ID) {
		super();
		Book_ID = book_ID;
		Book_Name = book_Name;
		Rack_ID = rack_ID;
	}
	
}
