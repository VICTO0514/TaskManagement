package model;

import java.time.LocalDateTime;

public class User {
	
	private int userId;
	private String name;
	private String email;
	private String password;
	private String role;
	private LocalDateTime created_at;
	private int created_by;
	private boolean isGlobalAdmin;
	
	public User() {}
	
	public User(int userId, String name, String email, String password, String role, LocalDateTime created_at,int created_by) {
		this.userId = userId;
		this.name = name;
		this.email = email;
		this.password = password;
		this.role = role;
		this.created_at = created_at;
		this.created_by = created_by;	}
	

    public User(int id, String name, String email, String password, String role, LocalDateTime created_at) {
        this.userId = id;
        this.name = name;
        this.email = email;
        this.password = password;
        this.role = role;
        this.created_at = created_at;
    }
	
	public int getUserId() {
		return userId;
	}
	public void setUserId(int userId) {
		this.userId = userId;
	}
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}

	
	public LocalDateTime getCreated_at() {
		return created_at;
	}
	public void setCreated_at(LocalDateTime created_at) {
		this.created_at = created_at;
	}
	
	
	public int getCreatedBy() {
		return created_by;
	}
	public void setCreatedBy(int created_by) {
		this.created_by = created_by;
	}
	
	
	public boolean getIsGlobalAdmin() {
	    return this.isGlobalAdmin;
	}
	public void setGlobalAdmin(boolean isGlobalAdmin) {
	    this.isGlobalAdmin = isGlobalAdmin;
	}
	
	
	public String toString() {
			return "User Id: " + userId + ", Name: " + name + ", Email: " + email 
					+ ", Password: " + password + ", Role: " + role + ", Created At" + created_at + ", Created By: " + created_by;
	}
}