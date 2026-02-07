
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Display</title>
</head>
<body>

<%
    String name = request.getParameter("name");
    String email = request.getParameter("email");
    int age = Integer.parseInt(request.getParameter("age"));
    
%>

<h3>Submitted Information</h3>

<p>Name: <%= (name != null ? name : "") %></p>
<p>Email: <%= (email != null ? email : "") %></p>
<p>Age: <%= (age >= 0 ? String.valueOf(age) : "Invalid age")%></p>

<%
    
        if (age < 18 && (age>=0)) {
%>
<p>You are under 18.</p>
<%
        } else if(age>=18) {
%>
<p>You are an adult.</p>
<%
        } else {
%>
<p>Please enter a valid number for age.</p>
<%
    }
%>



</body>
</html>
