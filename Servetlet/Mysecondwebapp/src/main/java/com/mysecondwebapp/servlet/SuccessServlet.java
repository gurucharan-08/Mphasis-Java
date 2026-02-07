package com.mysecondwebapp.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/success")
public class SuccessServlet extends HttpServlet{
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		resp.setContentType("text/html");
		String fname = req.getParameter("fname");
		String email= req.getParameter("email");
		PrintWriter out =resp.getWriter();
		if((Boolean)req.getAttribute("flag")) {
			out.println("<h1>User already Registered</h1>");}
		else {
			out.println("<h3>Thank You for Registration!!</h3>");
			out.println("<h3>" + fname +","+ email +"</h3>");
		}
		
	}

}
