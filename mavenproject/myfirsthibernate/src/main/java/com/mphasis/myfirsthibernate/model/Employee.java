package com.mphasis.myfirsthibernate.model;



import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="employees")
public class Employee {
		@Id
		@Column(name="id",length=5)
		private String id;
		@Column(name="name",length=20)
		private String name;
		@ManyToOne(cascade = CascadeType.PERSIST)
		private Department department;
		
		public Employee() {
			// TODO Auto-generated constructor stub
		}

		public Employee(String id, String name) {
			super();
			this.id = id;
			this.name = name;
		}

		public String getId() {
			return id;
		}

		public void setId(String id) {
			this.id = id;
		}

		public String getName() {
			return name;
		}

		public void setName(String name) {
			this.name = name;
		}

		public Department getDepartment() {
			return department;
		}

		public void setDepartment(Department department) {
			this.department = department;
		}
		
		
			
	}
