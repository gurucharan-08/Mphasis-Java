package com.mphasis.myfirsthibernate.main;

import com.mphasis.myfirsthibernate.DAO.StudentDAO;
import com.mphasis.myfirsthibernate.model.Locker;
import com.mphasis.myfirsthibernate.model.Student;

public class MainStudent {
	
	public static void main(String[] args) {
		
		StudentDAO studentDAO= new StudentDAO();
		/*Locker locker=new Locker("L1","2nd Floor");
		Student s1= new Student("S1","Guru");
		s1.setLocker(locker);
		studentDAO.save(s1,locker);
		*/
		Student s= studentDAO.findBy("S1");
		
		System.out.println(s.getName());
		
	}
	
	
	
	

}
