package com.mphasis.myfirsthibernate.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import com.mphasis.myfirsthibernate.model.Address;
import com.mphasis.myfirsthibernate.model.User;
import com.mphasis.myfirsthibernate.util.HibernateUtil;

public class MainUser {
	
	public static void main(String[] args) {
		save();
		
	}
	
	public static void save() {
		SessionFactory sf = HibernateUtil.getSessionFactory();
		Session session= sf.openSession();
		session.beginTransaction();
		
		Address adderss=new Address("Karadi IT park","pune","411029");
		User user=new User("U1","Guru");
		user.setAddress(adderss);
		session.persist(user);
		session.getTransaction().commit();
		System.out.println(user.getId()+" Records saved...");
		HibernateUtil.shutdown();
		
	}

}
