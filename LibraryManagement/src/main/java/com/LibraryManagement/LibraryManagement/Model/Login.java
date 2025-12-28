package com.LibraryManagement.LibraryManagement.Model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.*;

@Entity
public class Login {
	
    @Id
    private Integer User_Id;

    @Column(name = "User_Name") 
    private String user_name;
	private String Role;
	private String Email;
    private String Password;
	public Integer getUser_Id() {
		return User_Id;
	}
	public void setUser_Id(Integer user_Id) {
		User_Id = user_Id;
	}
	public String getUser_name() {
		return user_name;
	}
	public void setUser_name(String user_name) {
		this.user_name = user_name;
	}
	public String getRole() {
		return Role;
	}
	public void setRole(String role) {
		Role = role;
	}
	public String getEmail() {
		return Email;
	}
	public void setEmail(String email) {
		Email = email;
	}
	public String getPassword() {
		return Password;
	}
	public void setPassword(String password) {
		Password = password;
	}
	public Login(Integer user_Id, String user_name, String role, String email, String password) {
		super();
		User_Id = user_Id;
		this.user_name = user_name;
		Role = role;
		Email = email;
		Password = password;
	}
	public Login() {
		super();
		// TODO Auto-generated constructor stub
	}
    
		}
