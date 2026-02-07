package com.mphasis.springjdbcapp.main;

import java.util.List;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.mphasis.springjdbcapp.DAO.ContactDAO;
import com.mphasis.springjdbcapp.config.SpringConfig;
import com.mphasis.springjdbcapp.model.Contact;
import com.mphasis.springjdbcapp.service.ContactService;

public class MainApp {
	public static void main(String[] args) {
		//create (new Contact("C5","wick","wick@mnc.com"));
		delete("C5");
	}
	
	private static void read() {
		AnnotationConfigApplicationContext container= new AnnotationConfigApplicationContext(SpringConfig.class);
		ContactService cs= container.getBean("contactService",ContactService.class);
		List<Contact> contacts = cs.getAll();
		for(Contact c: contacts) {
			System.out.println(c.getId()+","+c.getName()+","+c.getEmail());
		}
		container.close();
		container.registerShutdownHook();

	}
	
	
	private static void create(Contact c) {
		AnnotationConfigApplicationContext container= new AnnotationConfigApplicationContext(SpringConfig.class);
		ContactService cs= container.getBean("contactService",ContactService.class);
		Contact contacts = cs.save(c);
		System.out.println(contacts+" \nSaved....");
		container.close();
		container.registerShutdownHook();
		
	}
	
	private static void delete(String id) {
		AnnotationConfigApplicationContext container= new AnnotationConfigApplicationContext(SpringConfig.class);
		ContactService cs= container.getBean("contactService",ContactService.class);
		Contact contacts = cs.delete(id);
		System.out.println(contacts+" \nSaved....");
		container.close();
		container.registerShutdownHook();
		
	}


}
