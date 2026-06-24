package com.rays.model;

import java.text.ParseException;
import java.text.SimpleDateFormat;

import com.rays.bean.ExamBean;

public class TestExamModel {
	public static void main(String[] args) {
		// testNextPk();
		// testAdd();
		// testUpdate();
		// testDelete();
		// testSearch();
	}

	private static void testSearch() {
		ExamBean bean = new ExamBean();
		ExamModel model = new ExamModel();
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		try {
			bean.setExamName("JAVA");
			/*bean.setId(1);
			
			bean.setDate(sdf.parse("2026-07-25"));
			bean.setTotalMarks(150);
			bean.setDuration(180);
			bean.setId(2);*/
			model.search(bean, 1, 5);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	private static void testDelete() {
		ExamBean bean = new ExamBean();
		ExamModel model = new ExamModel();
		bean.setId(7);
		model.delete(bean);

	}

	private static void testUpdate() {
		ExamBean bean = new ExamBean();
		ExamModel model = new ExamModel();
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		try {
			bean.setExamName("JAVA");
			bean.setDate(sdf.parse("2026-07-25"));
			bean.setTotalMarks("150");
			bean.setDuration("180");
			bean.setId(2);
			System.out.println("User Updated at key : ---> " + model.update(bean));
		} catch (ParseException e) {
			e.printStackTrace();
		}

	}

	private static void testAdd() {
		ExamBean bean = new ExamBean();
		ExamModel model = new ExamModel();
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		try {
			bean.setExamName("JAVA");
			bean.setDate(sdf.parse("2026-07-25"));
			bean.setTotalMarks("150");
			bean.setDuration("180");
			System.out.println("User Added at key : ---> " + model.add(bean));
		} catch (ParseException e) {
			e.printStackTrace();
		}

	}

	private static void testNextPk() {
		ExamModel model = new ExamModel();

		System.out.println("Next Pk --> " + model.nextPk());

	}

}
