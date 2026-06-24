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

@WebServlet("/BankListCtl")
public class BankListCtl extends HttpServlet{
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		List<BloodBean> list = null;
		BloodModel model = new BloodModel();

		int pageNo = 1;
		int pageSize = 5;

		try {
			list = model.search(null, pageNo, pageSize);
			req.setAttribute("list", list);
			req.setAttribute("pageNo", pageNo);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		RequestDispatcher rd = req.getRequestDispatcher("bankList.jsp");
		rd.forward(req, resp);
		
	}
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		BloodModel model = new BloodModel();
		BloodBean bean = new BloodBean();

		int pageNo = 1;
		int pageSize = 5;

		String op = req.getParameter("operation");
		String[] ids = req.getParameterValues("ids");

		if (op != null && op.equals("delete")) {

			if (ids != null && ids.length > 0) {
				for (String id : ids) {
					bean.setBloodBankId(Integer.parseInt(id));
					try {
						model.delete(bean);
						req.setAttribute("successMsg", "record deleted successfully");
					} catch (Exception e) {
						e.printStackTrace();
					}
				}
			} else {
				req.setAttribute("errorMsg", "select at least one record to delete");
			}

		}

		if (op != null && op.equals("search")) {
			bean.setBloodGroup(req.getParameter("bloodGroup"));
			bean.setLocation(req.getParameter("location"));
		}

		if (op != null && op.equals("next")) {
			pageNo = Integer.parseInt(req.getParameter("pageNo"));
			pageNo++;
		}

		if (op != null && op.equals("previous")) {
			pageNo = Integer.parseInt(req.getParameter("pageNo"));
			pageNo--;
		}

		List<BloodBean> list = null;

		try {
			list = model.search(bean, pageNo, pageSize);
			req.setAttribute("list", list);
			req.setAttribute("pageNo", pageNo);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		RequestDispatcher rd = req.getRequestDispatcher("bankList.jsp");
		rd.forward(req, resp);
	}
}
