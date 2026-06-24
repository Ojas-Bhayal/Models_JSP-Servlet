<%@ page import="com.rays.bean.ExamBean"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Update</title>
</head>
<body>
	<%@ include file="Header.jsp"%>
	<%
	ExamBean bean = (ExamBean) request.getAttribute("bean");
	%>
	<div align="center">
		<%
		String smsg = (String) request.getAttribute("successMsg");
		%>
		<%
		if (bean != null) {
		%>
		<h1>Update User</h1>
		<%
		} else {
		%>
		<h1>Add User</h1>
		<%
		}
		%>

		<h2 style="color: green"><%=smsg != null ? smsg : ""%></h2>

		<form action="UpdateCtl" method="post">
			<input type="hidden" name="id"
				value="<%=bean != null ? bean.getId() : ""%>">
			<table>

				<tr>
					<th>ID :</th>
					<td><input type="text" name="id"
						value="<%=bean != null ? bean.getId() : ""%>"
						placeholder="Enter Id"></td>
				</tr>
				<tr>
					<th>Exam Name :</th>
					<td><input type="text" name="getExamName"
						value="<%=bean != null ? bean.getExamName() : ""%>"
						placeholder="enter Exam name"></td>
				</tr>
				<tr>
					<th>Date :</th>
					<td><input type="date" name="date"
						value="<%=bean != null ? bean.getDate() : ""%>"
						placeholder="enter your Date"></td>
				</tr>
				<tr>
					<th>Total Marks :</th>
					<td><input type="text" name="totalMarks"
						value="<%=bean != null ? bean.getTotalMarks() : ""%>"
						placeholder="enter your Total Marks"></td>
				</tr>
				<tr>
					<th>Duration :</th>
					<td><input type="date" name="duration"
						value="<%=bean != null ? bean.getDuration() : ""%>"
						placeholder="enter your Duration"></td>
				</tr>
				<tr>
					<th></th>
					<td><input type="submit" name="operation"
						value="<%=bean != null ? "update" : "save"%>"></td>
				</tr>

			</table>

		</form>

	</div>
	<%@ include file="Footer.jsp"%>
</body>
</html>