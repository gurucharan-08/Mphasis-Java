package com.mphasis.myfirstspring.DAO;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.mphasis.myfirstspring.model.Contact;
@Repository("contactDAO")
public class ContactsDAO {
		@Autowired
		private  JdbcTemplate jdbcTemplate;

	    public List<Contact> findAll() {
	        String sql = "SELECT * FROM contacts ORDER BY id";
	        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Contact.class));
	    }

	

}
