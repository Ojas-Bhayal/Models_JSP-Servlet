<%@ page import="java.util.List"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.rays.bean.ExamBean"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Exam List</title>
</head>
<body>

	<%
	List<ExamBean> list = (List<ExamBean>) request.getAttribute("list");
	String smsg = (String) request.getAttribute("successMsg");
	String emsg = (String) request.getAttribute("errorMsg");
	int pageNo = (Integer) request.getAttribute("pageNo");
	int index = (pageNo - 1) * 5 + 1;
	%>

	<%@ include file="Header.jsp"%>

	<%
	if (list != null && list.size() != 0) {
	%>

	<div align="center">

		<h1>Exam List</h1>

		<h3 style="color: green;">
			<%=smsg != null ? smsg : ""%>
		</h3>

		<h3 style="color: red;">
			<%=emsg != null ? emsg : ""%>
		</h3>

		<form action="ExamListCtl" method="post">

			<table>
				<tr>
					<th>Exam Name</th>
					<td><input type="text" name="getExamName"
						placeholder="Search by Exam Name"></td>

					<th>Total Marks</th>
					<td><input type="text" name="totalMarks"
						placeholder="Search by Locaion"></td>

					<th>Duration</th>
					<td><input type="text" name="duration"
						placeholder="Search by Duration"></td>

					<td><button name="operation" value="search">Search</button></td>
				</tr>
			</table>

			<br>

			<table border="1" width="100%">
				<tr style="background-color: skyblue">
					<th>Select</th>
					<th>S.No.</th>
					<th>Blood Group</th>
					<th>Units Available</th>
					<th>Location</th>
					<th>Edit</th>
				</tr>

				<%
				Iterator<ExamBean> it = list.iterator();

				while (it.hasNext()) {

					ExamBean user = it.next();
				%>

				<tr align="center">

					<td><input type="checkbox" name="ids"
						value="<%=user.getId()%>"></td>

					<td><%=index++%></td>

					<td><%=user.getExamName()%></td>

					<td><%=user.getDate()%></td>

					<td><%=user.getTotalMarks()%></td>

					<td><%=user.getDuration()%></td>

					<td><a href="UpdateCtl?id=<%=user.getId()%>">Edit</a></td>

				</tr>

				<%
				}
				%>

			</table>

			<br>

			<table width="100%">
				<tr>

					<td><input type="submit" name="operation" value="previous"
						<%=pageNo == 1 ? "disabled" : ""%>></td>

					<td align="center"><input type="submit" name="operation"
						value="delete"></td>

					<td align="right"><input type="submit" name="operation"
						value="next" <%=list.size() < 5 ? "disabled" : ""%>></td>

				</tr>
			</table>

			<input type="hidden" name="pageNo" value="<%=pageNo%>">

		</form>

	</div>

	<%
	} else {
	%>

	<div align="center">

		<h2 style="color: red;">Record Not Found</h2>

		<h3>
			<a href="ExamListCtl">Back to User List</a>
		</h3>

	</div>

	<%
	}
	%>

</body>
</html>