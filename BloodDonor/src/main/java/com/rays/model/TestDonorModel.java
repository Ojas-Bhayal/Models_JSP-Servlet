package com.rays.model;

import java.util.Iterator;
import java.util.List;

import com.rays.bean.DonorBean;

public class TestDonorModel {
	public static void main(String[] args) {
		// testNexkPk();
		// testAdd();
		// testUpdate();
		// testDelete();
		// testSearch();
		testFindById();
	}

	private static void testFindById() {
		DonorModel model = new DonorModel();
		DonorBean bean = new DonorBean();
		
		bean.setId(1);
		List<DonorBean> list = model.findById(bean);
		Iterator<DonorBean> it = list.iterator();
		while (it.hasNext()) {
			bean = it.next();
			System.out.println("ID : " + bean.getId());
			System.out.println("Name : " + bean.getName());
			System.out.println("Blood Group : " + bean.getBloodGroup());
			System.out.println("City : " + bean.getCity());
			System.out.println("Mobile No : " + bean.getMobileNo());
			System.out.println("-----------------------------------------");
		}
	}

	private static void testSearch() {
		DonorModel model = new DonorModel();
		DonorBean bean = new DonorBean();
		// bean.setBloodGroup("O+");
		// bean.setId(1);
		bean.setCity("");
		List<DonorBean> list = model.search(bean, 1, 5);
		Iterator<DonorBean> it = list.iterator();
		while (it.hasNext()) {
			bean = it.next();
			System.out.println("ID : " + bean.getId());
			System.out.println("Name : " + bean.getName());
			System.out.println("Blood Group : " + bean.getBloodGroup());
			System.out.println("City : " + bean.getCity());
			System.out.println("Mobile No : " + bean.getMobileNo());
			System.out.println("-----------------------------------------");
		}
	}

	private static void testDelete() {
		DonorModel model = new DonorModel();
		DonorBean bean = new DonorBean();
		bean.setId(3);
		model.delete(bean);
	}
	private static void testUpdate() {
		DonorModel model = new DonorModel();
		DonorBean bean = new DonorBean();
		bean.setName("ABC");
		bean.setBloodGroup("AB+");
		bean.setCity("Indore");
		bean.setMobileNo("9876543210");
		bean.setId(2);
		model.update(bean);
	}

	private static void testAdd() {
		DonorModel model = new DonorModel();
		DonorBean bean = new DonorBean();
		bean.setName("YHN");
		bean.setBloodGroup("O-");
		bean.setCity("AS");
		bean.setMobileNo("958462301");

		System.out.println("User Added at Key -----> " + model.add(bean));
	}

	private static void testNexkPk() {
		DonorModel model = new DonorModel();
		System.out.println("Next PK ----> " + model.nextPk());
	}
}
