package com.crud.spring.demo.moduls;

public class User {
	private Long id;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getName() {
		return Name;
	}
	public void setName(String name) {
		Name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	private String Name;
	public User(Long id, String name, String email) {
		super();
		this.id = id;
		Name = name;
		this.email = email;
	}
	private String email;

}
