package com.rays.ctl;

import java.io.IOException;
import java.util.List;

import com.rays.bean.BloodBean;
import com.rays.model.BloodModel;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/UpdateCtl")
public class UpdateCtl extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		RequestDispatcher rd = req.getRequestDispatcher("update.jsp");
		rd.forward(req, resp);

	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		BloodBean bean = new BloodBean();
		BloodModel model = new BloodModel();
		try {
			
			bean.setBloodGroup(req.getParameter("bloodGroup"));
			bean.setUnitsAvailable(Integer.parseInt(req.getParameter("unitsAvailable")));
			bean.setLocation(req.getParameter("location"));
			bean.setBloodBankId(Long.parseLong(req.getParameter("bloodBankId")));
			req.setAttribute("bean", bean);
			model.update(bean);
			req.setAttribute("successMsg", "User Updated");
			
		} catch (Exception e) {
			req.setAttribute("errorMsg", "Can not Update User");
			e.printStackTrace();
		}
		RequestDispatcher rd = req.getRequestDispatcher("update.jsp");
		rd.forward(req, resp);
	}
}
