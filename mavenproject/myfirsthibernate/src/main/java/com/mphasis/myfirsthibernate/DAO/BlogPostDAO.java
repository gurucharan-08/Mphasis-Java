package com.mphasis.myfirsthibernate.DAO;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import com.mphasis.myfirsthibernate.model.BlogPost;
import com.mphasis.myfirsthibernate.util.HibernateUtil;

public class BlogPostDAO {
	
	private SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
	public BlogPost save(BlogPost blogpost) {
		Session session = sessionFactory.openSession();
		session.beginTransaction();
		session.persist(blogpost);
		session.getTransaction().commit();
		session.close();
		return blogpost;

}
}