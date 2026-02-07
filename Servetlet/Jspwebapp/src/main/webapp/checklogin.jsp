<html>
<head>

<link rel="stylesheet" href="style.css">
</head>
<body>

<jsp:include page="menu.jsp"></jsp:include>

<%
String login = request.getParameter("lg");
String password= request.getParameter("pw");
if(login.equals("Guru")&& password.equals("charan"))
{
	session.setAttribute("user", login);
%>
<h3>Welcome <%= login %></h3>
<%
}
else
{
%>
<h3>Invalid password</h3>
<%
}
%>
</body>
</html>
