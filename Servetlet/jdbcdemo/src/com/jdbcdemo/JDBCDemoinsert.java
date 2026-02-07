package com.jdbcdemo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class JDBCDemoinsert {
	public static void main(String[] args) {
	System.out.println("Welcome!!");
	String url = "jdbc:mysql://localhost/mpdb";
	String username ="root";
	String password ="root@39";
	try {
		Connection con = DriverManager.getConnection(url,username,password);
		String sql="insert into products values(?,?,?)";
		PreparedStatement stmt= con.prepareStatement(sql);
		stmt.setString(1,"P3");
		stmt.setString(2,"Keybord");
		stmt.setInt(3, 700);
		int n =stmt.executeUpdate();
		System.out.println(n +" records(s) inserted");
		
		stmt.close();
		con.close();
		
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
}
}


