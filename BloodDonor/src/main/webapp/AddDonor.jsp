<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Donor</title>
</head>
<body>
	<%
	String succ = (String) request.getAttribute("successMsg");
	String err = (String) request.getAttribute("errorMsg");
	%>
	<%@include file="Header.jsp"%>
	<div align="center">
		<h2>Login</h2>
		<h4 style="color: green"><%=(succ != null) ? succ : ""%></h4>
		<h4 style="color: red"><%=(err != null) ? succ : ""%></h4>

		<form action="DonorListCtl" method="post">
			<table>
				<tr>
					<th>Name <span style="color: red">*</span></th>
					<td><input type="text" name="name" placeholder="Enter Name"></td>
				</tr>
				<tr>
					<th>Blood Group <span style="color: red">*</span></th>
					<td><input type="text" name="bloodGroup"
						placeholder="Enter Blood Group"></td>
				</tr>
				<tr>
					<th>City <span style="color: red">*</span></th>
					<td><input type="text" name="city" placeholder="Enter City"></td>
				</tr>
				<tr>
					<th>Mobile No <span style="color: red">*</span></th>
					<td><input type="text" name="mobileNo"
						placeholder="Enter Mobile No"></td>
				</tr>
				<tr>
					<th></th>
					<td>
						<button type="submit" name="operation" value = "submit">Add Donor</button>
						<button type="reset" name="operation" value = "reset">Reset</button>
					</td>
				</tr>
			</table>
		</form>
	</div>
	<%@include file="Footer.jsp"%>
</body>
</html>