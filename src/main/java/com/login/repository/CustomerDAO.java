package com.login.repository;
import com.login.entity.Customer;

public interface CustomerDAO {
	//Method to insert a Customer record into the db
	public void insert(Customer customer);
	public int remove(Long phoneNo);
}
