package com.mphasis.myfirsthibernate.DAO;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import com.mphasis.myfirsthibernate.model.Locker;
import com.mphasis.myfirsthibernate.model.Student;
import com.mphasis.myfirsthibernate.util.HibernateUtil;

public class StudentDAO {
	
	
	public  Student findBy(String id) {
		SessionFactory sf = HibernateUtil.getSessionFactory();
		Session session= sf.openSession();
		session.beginTransaction();
		Student s=session.find(Student.class,id);
		
		session.getTransaction().commit();
		session.close();
		HibernateUtil.shutdown();
		return s;
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	public  void save(Student student,Locker locker) {
		SessionFactory sf = HibernateUtil.getSessionFactory();
		Session session= sf.openSession();
		session.beginTransaction();
		
		session.persist(student);
		session.persist(locker);
		System.out.println(student.getId()+" Records saved...");
		session.getTransaction().commit();
		session.close();
		HibernateUtil.shutdown();
		
	}

}
