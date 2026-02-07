package com.mphasis.myfirsthibernate.main;

import org.hibernate.SessionFactory;
import org.hibernate.SharedSessionContract;
import org.hibernate.query.SelectionQuery;

import com.mphasis.myfirsthibernate.model.Product;
import com.mphasis.myfirsthibernate.util.HibernateUtil;

import java.util.List;

import org.hibernate.*;

public class MainProduct {

	
	public static void main(String[] args) {
		//read("P2");
		//delete();
		//save();
		 readAll();
		//update();
	}
	
	public static void save() {
		SessionFactory sf = HibernateUtil.getSessionFactory();
		Session session= sf.openSession();
		session.beginTransaction();
		Product p=new Product("P2","keyboard",1200);
		session.persist(p);
		session.getTransaction().commit();
		System.out.println(p.getCode()+" Records saved...");
		HibernateUtil.shutdown();
		
	}
	
	public static void read(String a) {
		SessionFactory sf = HibernateUtil.getSessionFactory();
		Session session= sf.openSession();
		session.beginTransaction();
		Product p= session.find(Product.class,a);
		System.out.println(p.getCode()+","+p.getName()+","+p.getPrice());
		session.getTransaction().commit();
		
		HibernateUtil.shutdown();
		
	}
	
	public static void delete() {
		SessionFactory sf = HibernateUtil.getSessionFactory();
		Session session= sf.openSession();
		session.beginTransaction();
		Product p= session.find(Product.class,"P2");
		session.remove(p);
		session.getTransaction().commit();
		System.out.println(p.getCode()+"Records Removed....");
		HibernateUtil.shutdown();
		
	}
	
	public static void update() {
		SessionFactory sf = HibernateUtil.getSessionFactory();
		Session session= sf.openSession();
		session.beginTransaction();
		Product p= session.find(Product.class,"P2");
		p.setPrice(2025);
		session.persist(p);
		session.getTransaction().commit();
		System.out.println(p.getCode()+"Records Updated...."+p.getPrice());
		HibernateUtil.shutdown();
		
	}
	
	public static void readAll() {
		SessionFactory sf = HibernateUtil.getSessionFactory();
		Session session= sf.openSession();
		session.beginTransaction();
		SelectionQuery<Product> query = session.createSelectionQuery("FROM Product",Product.class);
		List<Product> products = query.getResultList();
		//Product p= session.find(Product.class,a);
		for(Product p: products)
			System.out.println(p.getCode()+","+p.getName()+","+p.getPrice());
		session.getTransaction().commit();
		
		HibernateUtil.shutdown();
		
	}
	
	public static void readByPrice(int price) {
		SessionFactory sf = HibernateUtil.getSessionFactory();
		Session session= sf.openSession();
		session.beginTransaction();
		SelectionQuery<Product> query = session.createSelectionQuery("FROM Product p where p.price > :price",Product.class);
		query.setParameter("price",price);
		List<Product> products = query.getResultList();
		//Product p= session.find(Product.class,a);
		for(Product p: products)
			System.out.println(p.getCode()+","+p.getName()+","+p.getPrice());
		session.getTransaction().commit();
		
		HibernateUtil.shutdown();
		
	}
	
	
}
