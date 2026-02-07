package com.mphasis.myfirstmvnpro;

import java.util.ArrayList;
import java.util.List;

public class Department {
	
	private String did;
	private String name;
	private List<Employee> employees= new ArrayList<Employee>();
	
	public List<Employee> getEmployees() {
		return employees;
	}

	public void setEmployees(List<Employee> employees) {
		this.employees = employees;
	}

	public Department(String did, String name) {
		
		this.did = did;
		this.name = name;
	}

	public String getDid() {
		return did;
	}
	public void setDid(String did) {
		this.did = did;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	
	public void addEmployee(Employee e) {
		// TODO Auto-generated method stub
		employees.add(e);

	}
	
	public void removeEmployee(Employee e) {
		// TODO Auto-generated method stub
		employees.remove(e);

	}

}
