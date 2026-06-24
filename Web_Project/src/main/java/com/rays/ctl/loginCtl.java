package com.rays.ctl;

import java.io.IOException;

import com.rays.bean.UserBean;
import com.rays.model.UserModel;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/loginCtl")
public class loginCtl extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String op = req.getParameter("operation");
		if (op != null) {
			HttpSession session = req.getSession();
			session.invalidate();
			req.setAttribute("successMsg", "Logout Successful");
		}
		RequestDispatcher rd = req.getRequestDispatcher("Login.jsp");
		rd.forward(req, resp);
	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		UserBean bean = new UserBean();
		UserModel model = new UserModel();
		
		bean = model.authenticate(req.getParameter("email"), req.getParameter("password"));
		HttpSession session = req.getSession();
		if (bean != null) {
			session.setAttribute("user", bean);
			resp.sendRedirect("WelcomeCtl");
		}else {
			req.setAttribute("errorMsg", "Invalid Email or Password");
			RequestDispatcher rd = req.getRequestDispatcher("Login.jsp");
			rd.forward(req, resp);
		}
		
	}
	
}
