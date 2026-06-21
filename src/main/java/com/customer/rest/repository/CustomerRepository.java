package com.customer.rest.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.customer.rest.entites.Customer;

@Repository
public interface CustomerRepository  extends JpaRepository<Customer, Integer>{
//select * from cus where email=tarun and password=123
	@Query("select s from Customer s where email=:e and password=:p")
	public Optional<Customer> checkLogin(String e,String p);
}
