package com.rays.model;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Iterator;
import java.util.List;

import com.rays.bean.UserBean;

public class TestUserModel {

	public static void main(String[] args) throws ParseException {
		// testSearch();
		// testNextPk();
		testAdd();
	}

	private static void testSearch() {

		UserModel model = new UserModel();
		UserBean bean = new UserBean();
		bean.setFirstName("M");
		List<UserBean> list = model.search(bean,1,5);

		Iterator<UserBean> it = list.iterator();

		while (it.hasNext()) {
			bean = it.next();
			System.out.print(bean.getId());
			System.out.print("\t" + bean.getFirstName());
			System.out.print("\t" + bean.getLastName());
			System.out.print("\t" + bean.getLoginId());
			System.out.print("\t" + bean.getPassword());
			System.out.println("\t" + bean.getDob());
		}
	}

	private static void testNextPk() {
		UserModel model = new UserModel();

		int i = model.nextPk();
		System.out.println(" Next pk  is " + i);

	}

	private static void testAdd() throws ParseException {
		UserModel model = new UserModel();
		UserBean bean = new UserBean();
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		try {
			bean.setFirstName("Ojas");
			bean.setLastName("Bhayal");
			bean.setLoginId("ojas@gmail.com");
			bean.setPassword("1245");
			bean.setDob(sdf.parse("2006-12-14"));
			int i = model.add(bean);
			System.out.println("Data add " +i);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}
}