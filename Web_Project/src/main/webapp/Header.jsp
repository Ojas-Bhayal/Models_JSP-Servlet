<%@page import="com.rays.bean.UserBean"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Header</title>
</head>
<body>
	<%
	UserBean bean = (UserBean) session.getAttribute("user");
	%>
	<%
	if (bean != null) {
	%>
	<h2><%="Hii, " + bean.getFirstName()%>
	</h2>
	<a href="UserCtl.do">Add User</a> | 
	<a href="UserListCtl.do">Show User List</a> | 
	<a href="WelcomeCtl">Welcome</a> | 
	<a href="loginCtl?operation=logout">Logout</a>
	<%
	} else {
	%>
	<h2>Hello, Guest</h2>
	<a href="loginCtl">Login Here</a> | 
	<a href="registerCtl">Register Here</a>
	<%
	}
	%>
	<hr>
</body>
</html>