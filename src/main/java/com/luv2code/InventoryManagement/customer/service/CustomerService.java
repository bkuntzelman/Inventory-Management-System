package com.luv2code.InventoryManagement.customer.service;


import java.util.List;

import com.luv2code.InventoryManagement.customer.CustomerDTO;

public interface CustomerService {

		
		public List<CustomerDTO> getCustomer();
		
		public void saveCustomer(CustomerDTO theCustomer);

		public CustomerDTO getCustomer(int theId);

		public void deleteCustomer(int theId);
		
	}
