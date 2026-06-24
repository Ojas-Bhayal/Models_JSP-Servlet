<%@page import="java.util.Iterator"%>
<%@page import="java.util.List"%>
<%@page import="com.rays.bean.DonorBean"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Donor List</title>
</head>
<body>
	<%
	List<DonorBean> list = (List<DonorBean>) request.getAttribute("list");
	String succ = (String) request.getAttribute("successMsg");
	String err = (String) request.getAttribute("errorMsg");
	int pageNo = (Integer) request.getAttribute("pageNo");
	int index = (pageNo - 1) * 5 + 1;
	%>
	<%@include file="Header.jsp"%>

	<%
	if (list != null && list.size() != 0) {
	%>
	<div align="center">
		<h2>Login</h2>
		<h4 style="color: green"><%=(succ != null) ? succ : ""%></h4>
		<h4 style="color: red"><%=(err != null) ? succ : ""%></h4>

		<form action="DonorListCtl" method="post">
			<table>
				<tr>

					<th>Name</th>
					<td><input type="text" name="name"
						placeholder="Search by Name"></td>

					<th>Blood Group</th>
					<td><input type="text" name="bloodGroup"
						placeholder="Search by Blood Group"></td>

					<th>City</th>
					<td><input type="text" name="city"
						placeholder="Search by City"></td>

					<th>Mobile No</th>
					<td><input type="text" name="mobileNo"
						placeholder="Search by Mobile No"></td>

					<th></th>
					<td>
						<button type="submit" name="operation" value="search">Search</button>
						<button type="reset" name="operation" value="reset">Reset</button>
					</td>
				</tr>
			</table>

			<br>

			<table border="1" width="100%">
				<tr style="background-color: skyblue">
					<th>Select</th>
					<th>S.No.</th>
					<th>Name</th>
					<th>Blood Group</th>
					<th>City</th>
					<th>Mobile No</th>
					<th>Edit</th>
				</tr>

				<% Iterator<DonorBean> it = list.iterator();
					while (it.hasNext()){
						DonorBean bean = it.next();
				%>
				<tr align="center">

					<td><input type="checkbox" name="ids"
						value="<%=bean.getId()%>"></td>

					<td><%=index++%></td>

					<td><%=bean.getName()%></td>

					<td><%=bean.getBloodGroup()%></td>

					<td><%=bean.getCity()%></td>

					<td><%=bean.getMobileNo()%></td>

					<td><a href="AddDonorCtl?id=<%=bean.getId()%>">Edit</a></td>

				</tr>
				
				<%
				}
				%>
			</table>
			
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
			<a href="DonorListCtl">Back to User List</a>
		</h3>

	</div>

	<%
	}
	%>
	<%@include file="Footer.jsp"%>
</body>
</html>