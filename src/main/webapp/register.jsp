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
	<h1>Welcome to Registration Form</h1>
	<div class="container">
		<form action="<%= application.getContextPath() %>/register"
			method="post">
			<br>
			<br> <label> Name: <input type="text" name="name"
				placeholder="Enter your name" required /><br>
			<br>
			</label> <label> Email: <input type="email" name="email"
				placeholder="Enter your email" required /><br>
			<br>
			</label>
			 <label>Password: <input type="password" name="password"
				placeholder="Enter your password" required /><br>
			<br>
			</label>
			 <label > <input type="radio" name="gender" value="male" required>
				Male
			</label><br> 
			<label> <input type="radio" name="gender"
				value="female" required> Female
			</label
			><br> 
			<label> <input type="radio" name="gender"
				value="other" required> Other
			</label>
			<br> 
			<label for="city">Select your city:</label> <select
				name="city" id="city" required>
				<option value="">--Choose a city--</option>
				<option value="delhi">Delhi</option>
				<option value="mumbai">Mumbai</option>
				<option value="bangalore">Bangalore</option>
				<option value="chennai">Chennai</option>
				<option value="kolkata">Kolkata</option>
			</select> <br>
			<br>
			  <input type="submit" value="Submit"
				class="btn">
		</form>
	</div>
	<a href="<%= application.getContextPath() %>/login.jsp" class="btn">Login</a>
	
</body>
</html>