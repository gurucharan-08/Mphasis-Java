package com.jdbcdemo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class JDBCDemo {
	
	public static void main(String[] args) {
		System.out.println("Welcome!!");
		String url = "jdbc:mysql://localhost/mpdb";
		String username ="root";
		String password ="root@39";
		try {
			Connection con = DriverManager.getConnection(url,username,password);
			String sql="Select * from products";
			PreparedStatement stmt= con.prepareStatement(sql);
			ResultSet rs =stmt.executeQuery();
			while(rs.next()) {
				System.out.println(rs.getString("code")+","+rs.getString("name")+","+rs.getString("price"));
			}
			rs.close();
			stmt.close();
			con.close();
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
