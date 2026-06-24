<%@ page import="java.util.List"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.rays.bean.BloodBean"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>BloodBank List</title>
</head>
<body>

	<%
	List<BloodBean> list = (List<BloodBean>) request.getAttribute("list");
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

		<h1>Blood Bank List</h1>

		<h3 style="color: green;">
			<%=smsg != null ? smsg : ""%>
		</h3>

		<h3 style="color: red;">
			<%=emsg != null ? emsg : ""%>
		</h3>

		<form action="BankListCtl" method="post">

			<table>
				<tr>
					<th>Blood Group</th>
					<td><input type="text" name="bloodGroup"
						placeholder="Search by Blood Group"></td>

					<th>Location</th>
					<td><input type="text" name="location"
						placeholder="Search by Locaion"></td>

					<td><input type="submit" name="operation" value="search">
					</td>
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
				Iterator<BloodBean> it = list.iterator();

				while (it.hasNext()) {

					BloodBean user = it.next();
				%>

				<tr align="center">

					<td><input type="checkbox" name="ids"
						value="<%=user.getBloodBankId()%>"></td>

					<td><%=index++%></td>

					<td><%=user.getBloodGroup()%></td>

					<td><%=user.getUnitsAvailable()%></td>

					<td><%=user.getLocation()%></td>

					<td><a href="UpdateCtl?id=<%=user.getBloodBankId()%>">Edit</a></td>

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
			<a href="BankListCtl">Back to User List</a>
		</h3>

	</div>

	<%
	}
	%>

</body>
</html>