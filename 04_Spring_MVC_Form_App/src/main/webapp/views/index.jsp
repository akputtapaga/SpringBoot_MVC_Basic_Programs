<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<form action="user" method="post">
		<h1>USER REGISTRION FORM</h1>
		<table>
			<tr>
				<td>Name: </td>
				<td><input type="text" name="name" /></td>
			</tr>
			<tr>
				<td>Email: </td>
				<td><input type="email" name="email" /></td>
			</tr>
			<tr>
				<td>Phone No: </td>
				<td><input type="number" name="phoneNo" /></td>
			</tr>
			<tr>
				<td><input type="submit" value="Submit"/></td>
			</tr>
		</table>
		<h2><font color="green">${msg}</font></h2>
	</form>
</body>
</html>