<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Contacts</title>
<style>
    body {
        font-family: "Segoe UI", Roboto, Arial, sans-serif;
        padding: 30px;
        background: #f4f6f9;
    }

    h3 {
        margin-bottom: 20px;
        font-size: 24px;
        color: #333;
    }

    .success {
        background: #d1f7d1;
        border: 1px solid #7fd97f;
        color: #2a6c2a;
        padding: 10px 15px;
        border-radius: 4px;
        margin-bottom: 20px;
        width: fit-content;
    }

    .table-wrapper {
        background: white;
        padding: 20px;
        border-radius: 6px;
        box-shadow: 0px 3px 8px rgba(0,0,0,0.1);
        width: 80%;
        margin: auto;
    }

    table {
        width: 100%;
        border-collapse: collapse;
        margin-top: 10px;
        font-size: 16px;
    }

    table thead tr {
        background: #2c3e50;
        color: white;
    }

    table th, table td {
        padding: 12px 16px;
        text-align: left;
        border-bottom: 1px solid #ddd;
    }

    table tbody tr:nth-child(even) {
        background: #f9f9f9;
    }

    table tbody tr:hover {
        background: #eaf2ff;
        transition: 0.2s;
    }

    .add-button {
        display: inline-block;
        padding: 8px 15px;
        background: #007bff;
        color: white;
        text-decoration: none;
        border-radius: 4px;
        font-weight: bold;
        margin-bottom: 15px;
    }

    .add-button:hover {
        background: #0056b3;
    }
</style>
</head>
<body>

	<h3> contacts</h3>
	<table>
	<tr><th>Id</th><th>Name</th><th>Email</th></tr>
	<c:forEach var="c" items="${contacts}" >
	<tr><td>${c.id}</td><td>${c.name}</td><td>${c.email}</td></tr>
	</c:forEach>
	</table>
</body>
</html>