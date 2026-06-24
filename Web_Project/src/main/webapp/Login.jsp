<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login</title>
</head>
<body>
	<%@ include file="Header.jsp"%>
	<%
	String _suc = (String) request.getAttribute("successMsg");
	String _err = (String) request.getAttribute("errorMsg");
	%>

	<div align="center">
		<h3>Login to Our ORS</h3>

		<h3 style="color: green"><%=_suc != null ? _suc : ""%></h3>
		<h3 style="color: red"><%=_err != null ? _err : ""%></h3>

		<form action="loginCtl" method="post">
			<table>

				<tr>
					<th>Email <span style="color: red">*</span></th>
					<td><input type="email" name="email" value=""
						placeholder="Enter Email"></td>
				</tr>

				<tr>
					<th>Password <span style="color: red">*</span></th>
					<td><input type="password" name="password" value=""
						placeholder="Enter Password"></td>
				</tr>
				<tr>
					<th></th>
					<td><button name="button">Login</button>
						<button name="reset" type="reset">Reset</button>
						<button name="registration">
							<a href="registerCtl">Register</a>
						</button></td>
				</tr>
			</table>

		</form>
	</div>
	<%@ include file="Footer.jsp"%>
</body>
</html>