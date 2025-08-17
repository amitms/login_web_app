package com.login.service;

import com.login.dto.CustomerDTO;
import com.login.repository.CustomerDAO;
import com.login.repository.CustomerDAOImpl;
import com.login.service.CustomerService;

public class CustomerServiceImpl implements CustomerService{
	CustomerDAO customerDAO = new CustomerDAOImpl();
	
	@Override
	public void insert(CustomerDTO customer) {
		customerDAO.insert(CustomerDTO.prepareCustomerEntity(customer));
	}
	
	@Override
	public int remove(Long phoneNo) {
		return customerDAO.remove(phoneNo);
	}

}
