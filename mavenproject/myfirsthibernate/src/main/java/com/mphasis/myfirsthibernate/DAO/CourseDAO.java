package com.mphasis.myfirsthibernate.DAO;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import com.mphasis.myfirsthibernate.model.Course;
import com.mphasis.myfirsthibernate.model.Student;
import com.mphasis.myfirsthibernate.util.HibernateUtil;

public class CourseDAO {
	private SessionFactory sf= HibernateUtil.getSessionFactory();
	
	
	
	public Course save(Course course) {
		//SessionFactory sf = HibernateUtil.getSessionFactory();
		Session session= sf.openSession();
		session.beginTransaction();
		session.persist(course);
		session.getTransaction().commit();
		session.close();
		
		return course;
		
	}

}
