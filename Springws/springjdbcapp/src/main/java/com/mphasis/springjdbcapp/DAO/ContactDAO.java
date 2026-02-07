package com.mphasis.springjdbcapp.DAO;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Repository;

import com.mphasis.springjdbcapp.config.SpringConfig;
import com.mphasis.springjdbcapp.model.Contact;
import com.mphasis.springjdbcapp.service.ContactService;

@Repository("contactDAO")
public class ContactDAO {
	@Autowired
	private JdbcTemplate jdbcTemplate;
	
	public List<Contact> findAll(){
		String sql= "select * from contacts";
				return jdbcTemplate.query(sql, new BeanPropertyRowMapper<Contact>(Contact.class));
		
	}
	
	public Contact findById(String id){
		String sql= "select * from contacts where id = ?";
		Object params[] = { id };

		return jdbcTemplate.queryForObject(sql, new BeanPropertyRowMapper<Contact>(Contact.class));
		
	}



	
	
	public Contact save(Contact c) {
		String sql="insert into contacts(id,name,email) values(?,?,?)";
		Object params[] = {c.getId(),c.getName(),c.getEmail()};
		int n = jdbcTemplate.update(sql,params);
		if(n>0) {
			return c;
		}else {
			return null;
			
		}
		
	}
	
	private static void read(String id) {
		AnnotationConfigApplicationContext container= new AnnotationConfigApplicationContext(SpringConfig.class);
		ContactService cs= container.getBean("contactService",ContactService.class);
		Contact contacts = cs.getById(id);
		System.out.println(contacts);
		container.close();
		container.registerShutdownHook();
		
	}
	
	public Contact delete(String id) {
		String sql= "delete * from contacts where id = ?";
		Object params[] = { id };
		Contact c= findById(id);
		int n = jdbcTemplate.update(sql,params);
		if(n>0) {
			return c;
		}else {
			return null;
			
		}
		
	
		
	}
	
	
	

}
