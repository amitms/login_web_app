package com.login;
import java.util.Scanner;
import java.util.logging.Logger;

import com.login.dto.CustomerDTO;
import com.login.service.CustomerServiceImpl;
import com.login.service.CustomerService;

public class ClientApplication {
	private static final Logger LOGGER = Logger.getLogger(ClientApplication.class.getName());
	
	public static void main(String[] args) {
	CustomerService customerService = new CustomerServiceImpl();
	CustomerDTO customer = new CustomerDTO(123, "Lucy", 27, 'F', "USA", 3);
	customerService.insert(customer);
	LOGGER.info("Records are successfully added..");
	
	System.out.println("Enter the phone number of the Customer which has to be deleted.");
	Scanner scanner =new Scanner(System.in);
	Long phoneNo = scanner.nextLong();
	
	int result = customerService.remove(phoneNo);
	if (result == 1 ) {
		LOGGER.info("Success : Record deleted successfully");
	} else {
		LOGGER.info("Error : No record found for the given phone number ");
	}
	scanner.close();
}

}
