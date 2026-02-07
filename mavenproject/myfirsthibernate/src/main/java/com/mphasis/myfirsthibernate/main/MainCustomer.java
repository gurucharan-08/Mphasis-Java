package com.mphasis.myfirsthibernate.main;

import java.time.LocalDate;

import com.mphasis.myfirsthibernate.costomer.Customer;
import com.mphasis.myfirsthibernate.customerdao.CustomerDAO;

public class MainCustomer {
	public static void main(String[] args) {
		Customer c = new Customer(123, "guru@123.com", "guru", "123456789", LocalDate.parse("2025-01-20"));
		CustomerDAO customerDAO = new CustomerDAO();
		//customerDAO.saveCustomer(c);
		long id=123;
		//customerDAO.findCustomerById(id);
		customerDAO.update(id,"9876543210");

	}

}
