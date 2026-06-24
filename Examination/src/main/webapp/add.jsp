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
	String success = (String) request.getParameter("successMsg");
	String error = (String) request.getParameter("errorMsg");
	%>
	<div align="center">
	<h2>Add Exam Record</h2>
		<h3 style="color: green"><%=success != null ? success : ""%></h3>
		<h3 style="color: red"><%=error != null ? error : ""%></h3>

		<form action="AddCtl" method="post">
			<table>
				<tr>
					<th>Enter ID <span style="color: red">*</span>
					</th>
					<td><input type="text" name="id" placeholder="Enter ID">
					</td>
				</tr>
				<tr>
					<th>Enter Exam Name <span style="color: red">*</span>
					</th>
					<td><input type="text" name="getExamName"
						placeholder="Enter Exam Name"></td>
				</tr>
				<tr>
					<th>Enter Date <span style="color: red">*</span>
					</th>
					<td><input type="date" name="date" placeholder="Enter Date">
					</td>
				</tr>
				<tr>
					<th>Enter Total Marks <span style="color: red">*</span>
					</th>
					<td><input type="text" name="totalMarks"
						placeholder="Enter Total Marks"></td>
				</tr>
				<tr>
					<th>Enter Duration <span style="color: red">*</span>
					</th>
					<td><input type="text" name="duration"
						placeholder="Enter Duration"></td>
				</tr>
				<tr>
					<th></th>
					<td>
						<button name="operation" value="submit">Submit</button>
						<button name="operation" value="reset">Reset</button>
					</td>
				</tr>
			</table>
		</form>
	</div>
	<%@ include file="Footer.jsp"%>
</body>
</html>