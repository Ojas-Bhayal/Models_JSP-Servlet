<%@page import="com.rays.bean.UserBean"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add User Page</title>
</head>
<body>
	<%@ include file="Header.jsp"%>
	<%
	String _suc = (String) request.getAttribute("successMsg");
	String _err = (String) request.getAttribute("errorMsg");
	%>

	<div align="center">
		<h3>Add User into Our ORS</h3>
		<h3 style="color: green"><%=_suc != null ? _suc : ""%></h3>
		<h3 style="color: red"><%=_err != null ? _err : ""%></h3>
		<form action="UserCtl.do" method="post">
			<table>
				<tr>
					<th>First Name <span style="color: red">*</span></th>
					<td><input type="text" name="firstName" value=""
						placeholder="Enter First Name"></td>
				</tr>

				<tr>
					<th>Last Name <span style="color: red">*</span></th>
					<td><input type="text" name="lastName" value=""
						placeholder="Enter Last Name"></td>
				</tr>
				<tr>
					<th>Email <span style="color: red">*</span></th>
					<td><input type="email" name="login" value=""
						placeholder="Enter Email"></td>
				</tr>

				<tr>
					<th>Password <span style="color: red">*</span></th>
					<td><input type="password" name="password" value=""
						placeholder="Enter Password"></td>
				</tr>
				<tr>
					<th>Date of Birth <span style="color: red">*</span></th>
					<td><input type="date" name="dob" value=""></td>
				</tr>
				<tr>
					<th></th>
					<td><button name="button">Add User</button>
						<button name="reset" type="reset">Reset</button>
						<button name="login">
							<a href="loginCtl">Login</a>
						</button></td>
				</tr>
			</table>

		</form>
	</div>
	<%@ include file="Footer.jsp"%>
</body>
</html>