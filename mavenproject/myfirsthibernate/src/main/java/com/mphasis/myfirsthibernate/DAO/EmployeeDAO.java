package com.mphasis.myfirsthibernate.DAO;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import com.mphasis.myfirsthibernate.model.Employee;
import com.mphasis.myfirsthibernate.model.Student;
import com.mphasis.myfirsthibernate.util.HibernateUtil;

public class EmployeeDAO {
	private SessionFactory sf = HibernateUtil.getSessionFactory();
	public Employee save(Employee e) {
		
		Session session= sf.openSession();
		session.beginTransaction();
		session.persist(e);
		session.getTransaction().commit();
		session.close();
		return e;
		
	}
	
	
	
	
}
