package com.rays.ctl;

import java.io.IOException;

import com.rays.bean.BloodBean;
import com.rays.model.BloodModel;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/AddCtl")
public class AddCtl extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		RequestDispatcher rd = req.getRequestDispatcher("add.jsp");
		rd.forward(req, resp);

	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		BloodBean bean = new BloodBean();
		BloodModel model = new BloodModel();
		try {
			bean.setBloodBankId(Long.parseLong(req.getParameter("bloodBankId")));
			bean.setBloodGroup(req.getParameter("bloodGroup"));
			bean.setUnitsAvailable(Integer.parseInt(req.getParameter("unitsAvailable")));
			bean.setLocation(req.getParameter("location"));
			
			model.add(bean);
			req.setAttribute("successMsg", "User Added");
		} catch (Exception e) {
			req.setAttribute("errorMsg", "Can not Add User");
			e.printStackTrace();
		}
		RequestDispatcher rd = req.getRequestDispatcher("add.jsp");
		rd.forward(req, resp);
	}
}
