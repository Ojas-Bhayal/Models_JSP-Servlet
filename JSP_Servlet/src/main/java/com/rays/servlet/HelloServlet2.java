package com.rays.servlet;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/HelloServlet2")
public class HelloServlet2 extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		System.out.println("======= DO GET METHOD =======");

		RequestDispatcher rd = req.getRequestDispatcher("default.jsp");

		rd.forward(req, resp);
	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		System.out.println("====== DO POST METHOD ======");

		String Name = req.getParameter("Name");
		String email = req.getParameter("email");
		String password = req.getParameter("password");

		System.out.println(Name + "\n" + email + "\n" + password + "\n");
		req.setAttribute("successMsg", "user register successfully");
		RequestDispatcher rd = req.getRequestDispatcher("default.jsp");
		rd.forward(req, resp);
	}
}
