package com.mphasis.myfirsthibernate.DAO;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import com.mphasis.myfirsthibernate.model.CardPayment;
import com.mphasis.myfirsthibernate.model.Payment;
import com.mphasis.myfirsthibernate.model.UPIPayment;
import com.mphasis.myfirsthibernate.util.HibernateUtil;

public class PaymentDAO {
	private SessionFactory sf = HibernateUtil.getSessionFactory();
	
	public void save(Payment p) {
		Session session= sf.openSession();
		session.beginTransaction();
		session.persist(p);
		session.getTransaction().commit();
		session.close();
		System.out.println(p.getId()+" Payment Processed");
		
	}
	
	public void save(UPIPayment p) {
		Session session= sf.openSession();
		session.beginTransaction();
		session.persist(p);
		session.getTransaction().commit();
		session.close();
		System.out.println(p.getId()+" UPI Payment Processed");
		
	}
	public void save(CardPayment p) {
		Session session= sf.openSession();
		session.beginTransaction();
		session.persist(p);
		session.getTransaction().commit();
		session.close();
		System.out.println(p.getId()+" Card Payment Processed");
		
	}

}
