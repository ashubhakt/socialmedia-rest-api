package com.ashu.socialmedia_Restapi.user;

import java.time.LocalDateTime;


public class User {

	private Integer id;
	
	private String name;
	
	private LocalDateTime createdAt;
	
	public Integer getId() {
		return id;
	}
	
	public void setId(Integer id) {
		this.id = id;
	}
	
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public LocalDateTime getLocaldate() {
		return createdAt;
	}
	
	public void setLocaldate(LocalDateTime localdate) {
		this.createdAt = localdate;
	}
	
	public User(Integer id, String name, LocalDateTime localdate) {
		super();
		this.id = id;
		this.name = name;
		this.createdAt = localdate;
	}
	public User() {
		
	}
	
	@Override
	public String toString() {
		return "User [id=" + id + ", name=" + name + ", localdate=" + createdAt + "]";
	}
	
	
	
}
