<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link rel="stylesheet" href="<%= application.getContextPath() %>/css/style.css" >
</head>
<body>
<%
String name=(String)session.getAttribute("username");
String email=(String)session.getAttribute("email");

out.println("<h1>Welcome: " + name + "</h1>");
out.println("<h2>Email-id : " + email + "</h2>");
%>
<a href="<%= application.getContextPath() %>/logout" class="btn">Logout</a>


//to do today-> how to invalidate session and 2 .delete registration from database



<form action="<%= application.getContextPath() %>/delete" method="post">
		<h3 style="color:black">Wants to Delete your registration</h3>
		<input type="submit" value="Delete" class="btn" >
</form>
	</body>
</html>