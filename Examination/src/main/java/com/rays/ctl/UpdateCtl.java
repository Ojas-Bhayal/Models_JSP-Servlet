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

@WebServlet("/UpdateCtl")
public class UpdateCtl extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		ExamModel model = new ExamModel();

		String id = request.getParameter("id");

		if (id != null) {
			try {
				ExamBean bean = model.findByPk(Integer.parseInt(id));
				request.setAttribute("bean", bean);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}

		RequestDispatcher rd = request.getRequestDispatcher("update.jsp");
		rd.forward(request, response);
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		ExamModel model = new ExamModel();
		ExamBean bean = new ExamBean();

		String op = request.getParameter("operation");

		try {
			bean.setExamName(request.getParameter("getExamName"));
			bean.setDate(sdf.parse(request.getParameter("date")));
			bean.setTotalMarks(request.getParameter("totalMarks"));
			bean.setDuration(request.getParameter("duration"));

			if (op != null && op.equals("update")) {
				bean.setId(Integer.parseInt(request.getParameter("id")));
				model.update(bean);
				System.out.println("user added successfully");
				request.setAttribute("successMsg", "user updated successfully");
			} else {
				model.add(bean);
				System.out.println("user added successfully");
				request.setAttribute("successMsg", "user added successfully");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		RequestDispatcher rd = request.getRequestDispatcher("update.jsp");
		rd.forward(request, response);
	}

}