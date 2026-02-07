package com.studentmanagementsystem.servlet;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;


//@WebFilter("/*")
public class LoggingFilter extends HttpFilter implements Filter {
       
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
		// TODO Auto-generated method stub
		// place your code here
		HttpServletRequest req= (HttpServletRequest) request;
		HttpServletResponse res=(HttpServletResponse) response;
		System.out.println("Incoming------");
		System.out.println("URL:"+ req.getRequestURI());
		System.out.println("method:"+req.getMethod());
		System.out.println("remote address:"+ req.getRemoteAddr());
		System.out.println("response status:"+ res.getStatus());
		
		if(req.getRequestURI().equals("/Studentmanagementsystem/math"))
			throw new RuntimeException("Access denied..."+res.getStatus());
		long intime = System.currentTimeMillis();
		System.out.println("Intime:"+intime);
		
		

		// pass the request along the filter chain
		chain.doFilter(request, response);
	}

	
}
