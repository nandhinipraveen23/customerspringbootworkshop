package com.customer.rest.service;

import java.util.List;

import com.customer.rest.dto.CustomerDto;
import com.customer.rest.dto.LoginCustomerDto;

public interface CustomerService {

	public  CustomerDto insertCustomer(CustomerDto customerDto);
	public List<CustomerDto> getAllCustomers();
	public CustomerDto getByRegNo(Integer regno)throws Exception;
	public void deleteByRegNo(Integer regno)throws Exception;
	public  CustomerDto updateCustomer(CustomerDto customerDto);
	public void login(LoginCustomerDto loginCustomerDto)throws Exception;
}
