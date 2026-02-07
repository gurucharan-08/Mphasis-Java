package com.mphasis.myfirsthibernate.main;

import com.mphasis.myfirsthibernate.DAO.CourseDAO;
import com.mphasis.myfirsthibernate.model.Course;
import com.mphasis.myfirsthibernate.model.Participant;

public class MainCourse {
public static void main(String[] args) {
	save();
	
}
	
	
	
	private static void save() {
		Participant p1= new Participant("P1","Jhon");
		Participant p2=new Participant("P2","Wick");
		
		Course c1= new Course("C1","Java");
		p1.getCourses().add(c1);
		p2.getCourses().add(c1);
		
		c1.addParticipants(p1);
		c1.addParticipants(p2);
		CourseDAO courseDAO =new CourseDAO();
		courseDAO.save(c1);
	}
}
