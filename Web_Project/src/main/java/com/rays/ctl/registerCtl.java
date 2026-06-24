package com.rays.ctl;

import java.io.IOException;
import java.sql.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat;

import com.rays.bean.UserBean;
import com.rays.model.UserModel;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/registerCtl")
public class registerCtl extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		RequestDispatcher rd = req.getRequestDispatcher("Register.jsp");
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
			req.setAttribute("successMsg", "user saved successfully");
			req.setAttribute("bean", bean);
			System.out.println("user saved successfully");
		} catch (ParseException e) {
			req.setAttribute("errorMsg", e.getMessage());
			System.out.println("somthing wrong in saved user");
			e.printStackTrace();
		}
		
		RequestDispatcher rd = req.getRequestDispatcher("Register.jsp");
		rd.forward(req, resp);
		
	}

}
