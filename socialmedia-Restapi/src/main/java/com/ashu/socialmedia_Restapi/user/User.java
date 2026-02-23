package com.ashu.socialmedia_Restapi.user;

import java.time.LocalDateTime;
import java.util.List;

import com.ashu.socialmedia_Restapi.post.Post;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity(name = "user_details")
public class User {

	@Id
	@GeneratedValue
	private Integer id;
	
	@JsonProperty("user_name")
	private String name;
	
	private LocalDateTime createdAt;
	
	@OneToMany(mappedBy = "user")
	@JsonIgnore
	private List<Post> posts;
	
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
	
	public List<Post> getPosts() {
		return posts;
	}

	public void setPosts(List<Post> posts) {
		this.posts = posts;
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
