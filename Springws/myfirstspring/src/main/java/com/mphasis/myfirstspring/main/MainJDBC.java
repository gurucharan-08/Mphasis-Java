package com.mphasis.myfirstspring.main;

import java.util.List;

import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;

import com.mphasis.myfirstspring.DAO.ContactsDAO;
import com.mphasis.myfirstspring.model.Contact;

public class MainJDBC {
	
	public static void main(String[] args) {
		
	
	ClassPathXmlApplicationContext container = new ClassPathXmlApplicationContext("spring-config.xml");
	
	ContactsDAO contactsDAO= container.getBean("contactDAO",ContactsDAO.class);
	List<Contact> contacts = contactsDAO.findAll();
	for(Contact c: contacts)
		System.out.println(c.getId()+","+c.getName()+","+c.getEmail());

	container. close();
	container.registerShutdownHook();
	
	}
}











/*
  
  JdbcTemplate jd =container.getBean("jdbcTemplate",JdbcTemplate.class);
	List<Contact> contacts = jd.query("Select * from contacts", new BeanPropertyRowMapper<Contact>(Contact.class));
	for(Contact c: contacts)
		System.out.println(c.getId()+","+c.getName()+","+c.getEmail());
		
*/
