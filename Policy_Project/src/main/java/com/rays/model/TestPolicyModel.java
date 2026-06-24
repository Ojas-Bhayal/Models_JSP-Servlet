package com.rays.model;

import java.text.ParseException;
import java.text.SimpleDateFormat;

import com.rays.bean.PolicyBean;

public class TestPolicyModel {
	public static void main(String[] args) {
		// testNextPk();
		// testAdd();
		// testUpdate();
		// testDelete();
		testSearch();
	}

	private static void testSearch() {
		PolicyBean bean = new PolicyBean();
		PolicyModel model = new PolicyModel();
		bean.setPolicyCode("Code 4");
		model.search(bean,1,5);
		
	}

	private static void testDelete() {
		PolicyBean bean = new PolicyBean();
		PolicyModel model = new PolicyModel();
		bean.setPolicyId(7);
		model.delete(bean);
		
	}

	private static void testUpdate() {
		PolicyBean bean = new PolicyBean();
		PolicyModel model = new PolicyModel();
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		try {
			bean.setPolicyCode("Code 7");
			bean.setPolicyAmount(147852369);
			bean.setPolicyDate(sdf.parse("2026-07-25"));
			bean.setPolicyId(2);
		} catch (ParseException e) {
			e.printStackTrace();
		}

		System.out.println("User Updated at key : ---> " + model.update(bean));

	}

	private static void testAdd() {
		PolicyBean bean = new PolicyBean();
		PolicyModel model = new PolicyModel();
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		try {
			bean.setPolicyCode("Code 4");
			bean.setPolicyAmount(8462135);
			bean.setPolicyDate(sdf.parse("2001-12-27"));
		} catch (ParseException e) {
			e.printStackTrace();
		}

		System.out.println("User Added at key : ---> " + model.add(bean));
	}

	private static void testNextPk() {
		PolicyModel model = new PolicyModel();

		System.out.println("Next Pk --> " + model.nextPk());

	}

}
