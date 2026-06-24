package com.rays.ctl;

import java.io.IOException;

import com.rays.bean.DonorBean;
import com.rays.model.DonorModel;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/AddDonorCtl")
public class AddDonorCtl extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		RequestDispatcher rd = req.getRequestDispatcher("AddDonor.jsp");
		rd.forward(req, resp);
	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		DonorBean bean = new DonorBean();
		DonorModel model = new DonorModel();
		try {
			String name = req.getParameter("name");
			String bloodGroup = req.getParameter("bloodGroup");
			String city = req.getParameter("city");
			String mobileNo = req.getParameter("mobileNo");

			bean.setName(name);
			bean.setBloodGroup(bloodGroup);
			bean.setCity(city);
			bean.setMobileNo(mobileNo);
			model.add(bean);
			req.setAttribute("successMsg", "User Added");
		} catch (Exception e) {
			req.setAttribute("errorMsg", "Error Occured");
			e.printStackTrace();
		}
		RequestDispatcher rd = req.getRequestDispatcher("AddDonor.jsp");
		rd.forward(req, resp);
	}
}
