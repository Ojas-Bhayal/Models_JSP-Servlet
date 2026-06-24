package com.rays.ctl;

import java.io.IOException;
import java.util.List;

import com.rays.bean.ExamBean;
import com.rays.model.ExamModel;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/ExamListCtl")
public class ExamListCtl extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		List<ExamBean> list = null;
		ExamModel model = new ExamModel();

		int pageNo = 1;
		int pageSize = 5;

		try {
			list = model.search(null, pageNo, pageSize);
			req.setAttribute("list", list);
			req.setAttribute("pageNo", pageNo);
		} catch (Exception e) {
			e.printStackTrace();
		}
		RequestDispatcher rd = req.getRequestDispatcher("ExamList.jsp");
		rd.forward(req, resp);
	}
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		ExamBean bean = new ExamBean();
		ExamModel model = new ExamModel();
		int pageNo = 1;
		int pageSize = 5;
		String op = req.getParameter("operation");
		String[] ids = req.getParameterValues("ids");
		
		if (op != null && op.equals("delete")) {
			if (ids != null && ids.length > 0) {
				for (String id : ids) {
					bean.setId(Integer.parseInt(id));
					try {
						model.delete(bean);
						req.setAttribute("successMsg", "Exam Record Deleted successfully");
					} catch (Exception e) {
						e.printStackTrace();
					}
				}
			} else {
				req.setAttribute("errorMsg", "Select at least one record to delete");
			}
		}
		if (op != null && op.equals("previous")) {
			pageNo = Integer.parseInt(req.getParameter("pageNo"));
			pageNo--;
		}
		if (op != null && op.equals("next")) {
			pageNo = Integer.parseInt(req.getParameter("pageNo"));
			pageNo++;
		}
		
		if (op != null && op.equals("search")) {
			bean.setExamName(req.getParameter("getExamName"));
			bean.setTotalMarks(req.getParameter("totalMarks"));
			bean.setDuration(req.getParameter("duration"));
		}
		
		List<ExamBean> list = null;

		try {
			list = model.search(bean, pageNo, pageSize);
			req.setAttribute("list", list);
			req.setAttribute("pageNo", pageNo);
		} catch (Exception e) {
			e.printStackTrace();
		}
		RequestDispatcher rd = req.getRequestDispatcher("ExamList.jsp");
		rd.forward(req, resp);
	}
}
