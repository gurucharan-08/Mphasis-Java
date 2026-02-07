package com.studentmanagementsystem.servlet;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.*;

public class MathServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

    
        String institute =  getServletContext().getInitParameter("institute.name");
        String maxStudents = getServletContext().getInitParameter("max.students");

       
       
        String dept = getServletConfig().getInitParameter("department.name");
        String hod = getServletConfig().getInitParameter("hod.name");
        String courses = getServletConfig().getInitParameter("total.courses");

        out.println("<h2>" + institute + "</h2>");
        out.println("<h2>Department: " + dept + "</h2>");
        out.println("<h2>HOD: "+hod+"</h3>");
        out.println("<h2>Course: "+courses+"</h3>");
        out.println("<h2> Max Allowed std:"+ maxStudents+"</h2>");
    }
}

