package com.rays.ctl;

import java.io.IOException;
import java.text.SimpleDateFormat;

import com.rays.bean.ExamBean;
import com.rays.model.ExamModel;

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
		ExamBean bean = new ExamBean();
		ExamModel model = new ExamModel();
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		try {
			bean.setId(Integer.parseInt(req.getParameter("id")));
			bean.setExamName(req.getParameter("getExamName"));
			bean.setDate(sdf.parse(req.getParameter("date")));
			bean.setTotalMarks(req.getParameter("totalMarks"));
			bean.setDuration(req.getParameter("duration"));
			model.add(bean);
			req.setAttribute("successMsg", "Exam Record Added");
		}catch (Exception e) {
			req.setAttribute("errorMsg", "Can not Add Exam Record");
			e.printStackTrace();
		}
		
		RequestDispatcher rd = req.getRequestDispatcher("add.jsp");
		rd.forward(req, resp);
	}
}
