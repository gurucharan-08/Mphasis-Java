package com.mphasis.myfirsthibernate.customerdao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import com.mphasis.myfirsthibernate.costomer.Customer;
import com.mphasis.myfirsthibernate.util.HibernateUtil;

public class CustomerDAO {
	
	
	public void saveCustomer(Customer customer) {
		SessionFactory sf = HibernateUtil.getSessionFactory();
		Session session= sf.openSession();
		session.beginTransaction();
		
		//Product p=new Product("P2","keyboard",1200);
		session.persist(customer);
		session.getTransaction().commit();
		System.out.println(customer.getCustomerId()+" Records saved...");
		HibernateUtil.shutdown();
		
	}
	
	public Customer   findCustomerById(Long id) {
		SessionFactory sf = HibernateUtil.getSessionFactory();
		Session session= sf.openSession();
		session.beginTransaction();
		Customer c= session.find(Customer.class,id);
		session.getTransaction().commit();
		HibernateUtil.shutdown();
		System.out.println(c.getCustomerId()+","+c.getFullName());
		return c;
		
}
	
	
	
	public  void update(Long id, String newPhone) {
		SessionFactory sf = HibernateUtil.getSessionFactory();
		Session session= sf.openSession();
		session.beginTransaction();
		Customer c= session.find(Customer.class,id);
		c.setPhoneNumber(newPhone);
		session.persist(c);
		session.getTransaction().commit();
		System.out.println(c.getCustomerId()+"Records Updated...."+c.getPhoneNumber());
		HibernateUtil.shutdown();
		
	}
}