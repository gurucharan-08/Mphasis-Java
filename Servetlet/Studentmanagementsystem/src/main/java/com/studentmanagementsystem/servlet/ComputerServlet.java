package com.studentmanagementsystem.servlet;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.*;

public class ComputerServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

     
        String institute = getServletContext().getInitParameter("institute.name");
        String maxStudents = getServletContext().getInitParameter("max.students");

     
       
        String dept = getServletConfig().getInitParameter("department.name");
        String hod = getServletConfig().getInitParameter("hod.name");
        String courses = getServletConfig().getInitParameter("total.courses");

        out.println("<h2>" + institute + "</h2>");
        out.println("<h3>Department: " + dept + "</h3>");
        out.println("<h3>HOD: " + hod + "</h3>");
        out.println("<h3>Courses: " + courses + "</p>");
        out.println("<h3>Max Students Allowed: " + maxStudents + "</p>");
    }
}
