package com.my_webApp.project.ebook.dto;

import java.util.Objects;


public class User {

	private int id;
	private String userName;
	private String userEmail;
	private String userPassword;
	
	public User(){}
	
	public User(String userName, String userEmail, String userPassword){
		setUserName(userName);
		setUserEmail(userEmail);
		setUserPassword(userPassword);
	}
	
	

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getUserEmail() {
		return userEmail;
	}

	public void setUserEmail(String userEmail) {
		this.userEmail = userEmail;
	}

	public String getUserPassword() {
		return userPassword;
	}

	public void setUserPassword(String userPassword) {
		this.userPassword = userPassword;
	}

	@Override
	public int hashCode() {
		return Objects.hash(userEmail, userName, userPassword);
	}



	@Override
	public String toString() {
		return "User [userName=" + userName + ", userEmail=" + userEmail + ", userPassword="
				+ userPassword + "]";
	}



	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		User other = (User) obj;
		return Objects.equals(userEmail, other.userEmail) && Objects.equals(userName, other.userName)
				&& Objects.equals(userPassword, other.userPassword);
	}
    
	

	
}
