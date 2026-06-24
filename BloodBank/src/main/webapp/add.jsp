<%@page import="com.rays.bean.BloodBean"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add User</title>
</head>
<body>
	<%@ include file="Header.jsp"%>
	<%
	String _suc = (String) request.getAttribute("successMsg");
	String _err = (String) request.getAttribute("errorMsg");
	%>

	<div align="center">
		<h3>Add Record into BloodBank</h3>
		<h3 style="color: green"><%=_suc != null ? _suc : ""%></h3>
		<h3 style="color: red"><%=_err != null ? _err : ""%></h3>
		<form action="AddCtl" method="post">
			<table>
				<tr>
					<th>Blood Bank ID <span style="color: red">*</span></th>
					<td><input type="text" name="bloodBankId" value=""
						placeholder="Enter ID"></td>
				</tr>

				<tr>
					<th>Blood Group <span style="color: red">*</span></th>
					<td><input type="text" name="bloodGroup" value=""
						placeholder="Enter Blood Group"></td>
				</tr>
				<tr>
					<th>Units Available <span style="color: red">*</span></th>
					<td><input type="text" name="unitsAvailable" value=""
						placeholder="Enter Units Available"></td>
				</tr>
				<tr>
					<th>Location <span style="color: red">*</span></th>
					<td><input type="text" name="location" value=""
						placeholder="Enter Location"></td>
				</tr>
				<tr>
					<th></th>
					<td><button name="button">Add User</button>
						<button name="reset" type="reset">Reset</button></td>
				</tr>
			</table>

		</form>
	</div>
	<%@ include file="Footer.jsp"%>
</body>
</html>