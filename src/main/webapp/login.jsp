<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link rel="stylesheet"
	href="<%= application.getContextPath() %>/css/style.css">
</head>
<body>
	<h1>Welcome to Login Page</h1>

	<div class="container">
		<form action="<%= application.getContextPath() %>/login" method="post">
			<input type="text" name="email" placeholder="Enter your Email"
				required /><br>
			<br> <input type="password" name="password"
				placeholder="Enter your password" required /><br>
			<br> <input type="submit" value="Login" class="btn">
		</form>
		<br>
		<br>
	</div>
	<a href="<%= application.getContextPath() %>/register.jsp" class="btn">Register
		New User</a>

</body>
</html>