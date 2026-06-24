<%@ page import="java.util.List"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.rays.bean.UserBean"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>User List</title>
</head>
<body>

	<%
	List<UserBean> list = (List<UserBean>) request.getAttribute("list");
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

		<h1>User List</h1>

		<h3 style="color: green;">
			<%=smsg != null ? smsg : ""%>
		</h3>

		<h3 style="color: red;">
			<%=emsg != null ? emsg : ""%>
		</h3>

		<form action="UserListCtl.do" method="post">

			<table>
				<tr>
					<th>First Name</th>
					<td>
						<input type="text" name="firstName"
							placeholder="Search by First Name">
					</td>

					<th>Last Name</th>
					<td>
						<input type="text" name="lastName"
							placeholder="Search by Last Name">
					</td>

					<td>
						<input type="submit" name="operation" value="search">
					</td>
				</tr>
			</table>

			<br>

			<table border="1" width="100%">
				<tr style="background-color: skyblue">
					<th>Select</th>
					<th>S.No.</th>
					<th>First Name</th>
					<th>Last Name</th>
					<th>Login</th>
					<th>Password</th>
					<th>DOB</th>
					<th>Edit</th>
				</tr>

				<%
				Iterator<UserBean> it = list.iterator();

				while (it.hasNext()) {

					UserBean user = it.next();
				%>

				<tr align="center">

					<td>
						<input type="checkbox" name="ids"
							value="<%=user.getId()%>">
					</td>

					<td><%=index++%></td>

					<td><%=user.getFirstName()%></td>

					<td><%=user.getLastName()%></td>

					<td><%=user.getLoginId()%></td>

					<td><%=user.getPassword()%></td>

					<td><%=user.getDob()%></td>

					<td>
						<a href="UserCtl.do?id=<%=user.getId()%>">Edit</a>
					</td>

				</tr>

				<%
				}
				%>

			</table>

			<br>

			<table width="100%">
				<tr>

					<td>
						<input type="submit" name="operation" value="previous"
							<%=pageNo == 1 ? "disabled" : ""%>>
					</td>

					<td align="center">
						<input type="submit" name="operation" value="delete">
					</td>

					<td align="right">
						<input type="submit" name="operation" value="next"
							<%=list.size() < 5 ? "disabled" : ""%>>
					</td>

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
			<a href="UserListCtl">Back to User List</a>
		</h3>

	</div>

	<%
	}
	%>

</body>
</html>