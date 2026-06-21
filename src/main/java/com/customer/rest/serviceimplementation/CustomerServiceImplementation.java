package com.customer.rest.serviceimplementation;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.customer.rest.dto.CustomerDto;
import com.customer.rest.dto.LoginCustomerDto;
import com.customer.rest.entites.Customer;
import com.customer.rest.repository.CustomerRepository;
import com.customer.rest.service.CustomerService;

@Service
public class CustomerServiceImplementation implements CustomerService {

	@Autowired
	CustomerRepository customerRepository;
	
	@Override
	public CustomerDto insertCustomer(CustomerDto customerDto) {
		 //nandhini,nandhini@gmail.com,123
		Customer newCus= new Customer();
		//nandhini,nandhini@gmail.com,123
		
		newCus.setName(customerDto.getName());
		newCus.setEmail(customerDto.getEmail());
		newCus.setPassword(customerDto.getPassword());
				
	Customer resCustomer=	customerRepository.save(newCus);
	//1,nandhini,nandhini@gmail.com,123
	customerDto.setRegNo(resCustomer.getRegNo());
		return customerDto;
	}

	@Override
	public List<CustomerDto> getAllCustomers() {
		 List<Customer> allCustomers=	 customerRepository.findAll();
		 //1 , 2 nand, 3 gopal, 4 tarun
		List<CustomerDto> allCusDto= new ArrayList(); 
		//1 , 2 nand, 3 gopal, 4 tarun
		for(Customer c : allCustomers)
		{
			CustomerDto cusDto = new CustomerDto();
			cusDto.setRegNo(c.getRegNo());
			cusDto.setName(c.getName());
			cusDto.setEmail(c.getEmail());
			cusDto.setPassword(c.getPassword());
			allCusDto.add(cusDto);
		}
		return allCusDto;
	}

	@Override
	public CustomerDto getByRegNo(Integer regno) throws Exception {
		 
		
	Customer c=	customerRepository.findById(regno) 
		.orElseThrow(()->new Exception("Reg no not found: "+ regno));
	
	CustomerDto cusDto = new CustomerDto();
	cusDto.setRegNo(c.getRegNo());
	cusDto.setName(c.getName());
	cusDto.setEmail(c.getEmail());
	cusDto.setPassword(c.getPassword());
		return cusDto;
	}

	@Override
	public void deleteByRegNo(Integer regno) throws Exception {
		Customer c=	customerRepository.findById(regno) 
				.orElseThrow(()->new Exception("Reg no not found: "+ regno));
		
		customerRepository.delete(c);
		
	}

	@Override
	public CustomerDto updateCustomer(CustomerDto customerDto) {
		 //2,tarun,tarun@gmail.com,123
			Customer newCus= new Customer();
			//2,tarun,tarun1@gmail.com,123
			newCus.setRegNo(customerDto.getRegNo());
			newCus.setName(customerDto.getName());
			newCus.setEmail(customerDto.getEmail());
			newCus.setPassword(customerDto.getPassword());
					
		 	customerRepository.save(newCus);
	 
			return customerDto;
	}

	@Override
	public void login(LoginCustomerDto loginCustomerDto) throws Exception {
		System.err.println("loginCustomerDto..... "+ loginCustomerDto);
	Customer c=	 customerRepository.checkLogin(loginCustomerDto.getEmail(), loginCustomerDto.getPassword())
		.orElseThrow(()-> new Exception("Invalid user or password"));
	System.err.println("the u p "+c);
	}

}
