package com.customer.rest.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.customer.rest.dto.CustomerDto;
import com.customer.rest.dto.LoginCustomerDto;
import com.customer.rest.dto.ResponseMsg;
import com.customer.rest.service.CustomerService;

@RestController
@RequestMapping("/hackforge")
@CrossOrigin(origins="http://127.0.0.1:5500/")
public class CustomerController {
	@Autowired
	CustomerService customerService;
	
	@PostMapping("/newcusomter")
	public ResponseEntity<CustomerDto> addCustomer(@RequestBody CustomerDto customerDto) 
	{
		 
	  CustomerDto customer=	customerService.insertCustomer(customerDto);
	  return new ResponseEntity<CustomerDto>(customer,HttpStatus.CREATED);
	}
	
	
	@PutMapping("/editcustomer")
	public ResponseEntity<CustomerDto> editCustomer(@RequestBody CustomerDto customerDto) 
	{
		 
	  CustomerDto customer=	customerService.updateCustomer(customerDto);
	  return new ResponseEntity<CustomerDto>(customer,HttpStatus.CREATED);
	}
	
	
	@GetMapping("/all")
	public ResponseEntity<List<CustomerDto>> findAllCustomers()
	{
		List<CustomerDto> customers=customerService.getAllCustomers();
		return new ResponseEntity<List<CustomerDto>>(customers,HttpStatus.OK);
	}
	
	@GetMapping("/customer/{id}")
	public  ResponseEntity<?> fetchByRegNo(@PathVariable("id") Integer regno) throws Exception 
	{
		try {
		CustomerDto cus= customerService.getByRegNo(regno);
		return new ResponseEntity<CustomerDto>(cus,HttpStatus.OK);
		}
		catch (Exception e)
		{
			return ResponseEntity.badRequest().body(new ResponseMsg(e.getMessage()));
		}
	}

	@DeleteMapping("/customer/cus/{regno}")
	public ResponseEntity<?> removeByRegNo(@PathVariable Integer regno) throws Exception
	{
		try
		{
			customerService.deleteByRegNo(regno);
			return ResponseEntity.ok(new ResponseMsg("deleted Successfully"));
		}
		catch(Exception e)
		{
			return ResponseEntity.badRequest().body(new ResponseMsg(e.getMessage()));
		}
	}
	
	@PostMapping("/login")
	public ResponseEntity<?> signin(@RequestBody LoginCustomerDto loginCustomerDto) throws Exception{
		try
		{
			customerService.login(loginCustomerDto);
			return ResponseEntity.ok(new ResponseMsg("Login Success"));
		}
		catch(Exception e)
		{
			return ResponseEntity.badRequest().body(new ResponseMsg(e.getMessage()));
		}
	}
}
