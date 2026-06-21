package com.customer.rest.entites;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="cus")
public class Customer { // customer
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	Integer regNo;
	@Column(name="cusname")
	String name;
	String email;
	String password;
	public Customer(Integer regNo, String name, String email, String password) {
		super();
		this.regNo = regNo;
		this.name = name;
		this.email = email;
		this.password = password;
	}
	public Customer() {
		super();
	}
	public Integer getRegNo() {
		return regNo;
	}
	public void setRegNo(Integer regNo) {
		this.regNo = regNo;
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
	
	
}
