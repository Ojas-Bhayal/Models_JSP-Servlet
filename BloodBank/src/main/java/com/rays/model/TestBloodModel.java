package com.rays.model;

import java.util.Iterator;
import java.util.List;

import com.rays.bean.BloodBean;

public class TestBloodModel {
	public static void main(String[] args) {
		// testNextPk();
		// testAdd();
		// testUpdate();
		// testDelete();
		testSearch();

	}

	private static void testSearch() {
		BloodBean bean = new BloodBean();
		BloodModel model = new BloodModel();
		bean.setLocation("ABC Blood Bank");
		List<BloodBean> list = model.search(bean, 1, 5);
		Iterator<BloodBean> it = list.iterator();
		while (it.hasNext()) {
			bean = it.next();
			System.out.println("Blood Bank ID : " + bean.getBloodBankId());
			System.out.println("Blood Bank ID : " + bean.getBloodGroup());
			System.out.println("Blood Bank ID : " + bean.getUnitsAvailable());
			System.out.println("Blood Bank ID : " + bean.getLocation());
			System.out.println("------------------------------------------------");
		}
		
	}

	private static void testDelete() {
		BloodBean bean = new BloodBean();
		BloodModel model = new BloodModel();
		bean.setBloodBankId(10);
		
		System.out.println("User Deleted at -----> " + model.delete(bean));
	}

	private static void testUpdate() {
		BloodBean bean = new BloodBean();
		BloodModel model = new BloodModel();
		bean.setBloodGroup("B+");
		bean.setUnitsAvailable(5);
		bean.setLocation("ABC Blood Bank");
		bean.setBloodBankId(9);
		
		System.out.println("User Updated at -----> " + model.update(bean));
		
	}

	private static void testAdd() {
		BloodBean bean = new BloodBean();
		BloodModel model = new BloodModel();
		
		bean.setBloodGroup("XY+");
		bean.setUnitsAvailable(13);
		bean.setLocation("XYZ Blood Bank");
		System.out.println("User Added at -----> " + model.add(bean));
		
	}

	private static void testNextPk() {
		BloodModel model = new BloodModel();
		System.out.println("Next Primary Key ----> " + model.nextPk());
	}
}
