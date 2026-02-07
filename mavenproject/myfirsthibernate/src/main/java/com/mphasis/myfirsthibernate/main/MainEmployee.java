package com.mphasis.myfirsthibernate.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import com.mphasis.myfirsthibernate.DAO.EmployeeDAO;
import com.mphasis.myfirsthibernate.model.Department;
import com.mphasis.myfirsthibernate.model.Employee;
import com.mphasis.myfirsthibernate.util.HibernateUtil;


public class MainEmployee {

	
	//save();
	//	read();
	
	public static void main(String[] args) {
		
	}
	
	public MainEmployee() {
		// TODO Auto-generated constructor stub
	}
	
	
	
	public Employee saved() {
		
		Department department= new Department("D1","Sales");
		Employee e = new Employee("E1","Guru");
		e.setDepartment(department);
	    
		EmployeeDAO employeeDAO= new EmployeeDAO();
		Employee newemp= employeeDAO.save(e);
		System.out.println(newemp.getId()+" Saved....");
		return newemp;
	}
	
	
	private SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
	public Employee save(Employee e) {
		Session session = sessionFactory.openSession();
		session.beginTransaction();
		session.persist(e);
		session.getTransaction().commit();
		return e;
		
		
	}
}
