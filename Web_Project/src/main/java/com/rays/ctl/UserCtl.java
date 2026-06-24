package com.rays.ctl;

import java.io.IOException;
import java.text.SimpleDateFormat;

import com.rays.bean.UserBean;
import com.rays.model.UserModel;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/UserCtl.do")
public class UserCtl extends HttpServlet {
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		RequestDispatcher rd = req.getRequestDispatcher("User.jsp");
		rd.forward(req, resp);
	}
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		UserModel model = new UserModel();
		UserBean bean = new UserBean();
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		
		try {
			bean.setFirstName(req.getParameter("firstName"));
			bean.setLastName(req.getParameter("lastName"));
			bean.setLoginId(req.getParameter("login"));
			bean.setPassword(req.getParameter("password"));
			bean.setDob(sdf.parse(req.getParameter("dob")));
			
			model.add(bean);
			req.setAttribute("successMsg", "User Added");
		}catch (Exception e) {
			req.setAttribute("errorMsg", "User With Same Login Exists");
			e.printStackTrace();
		}
		
		RequestDispatcher rd = req.getRequestDispatcher("User.jsp");
		rd.forward(req, resp);
	}

}
