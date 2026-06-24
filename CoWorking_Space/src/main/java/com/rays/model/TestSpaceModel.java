package com.rays.model;

import com.rays.bean.SpaceBean;

public class TestSpaceModel {
	public static void main(String[] args) {
		// testNextPk();
		// testAdd();
		// testUpdate();
		// testDelete();
		testSearch();
	}

	private static void testSearch() {
		SpaceBean bean = new SpaceBean();
		SpaceModel model = new SpaceModel();
		bean.setSpaceName("Space 1");
		model.search(bean, 1, 5);

	}

	private static void testDelete() {
		SpaceBean bean = new SpaceBean();
		SpaceModel model = new SpaceModel();
		bean.setId(6);
		model.delete(bean);

	}

	private static void testUpdate() {
		SpaceBean bean = new SpaceBean();
		SpaceModel model = new SpaceModel();

		bean.setSpaceName("Space 3");
		bean.setLocation("Rays Tech Indore");
		bean.setCapacity(200);
		bean.setRent(135000);
		bean.setId(6);

		System.out.println("User Updated at key : ---> " + model.update(bean));

	}

	private static void testAdd() {
		SpaceBean bean = new SpaceBean();
		SpaceModel model = new SpaceModel();

		bean.setSpaceName("Space 3");
		bean.setLocation("Rays Tech Raipur");
		bean.setCapacity(100);
		bean.setRent(12500.0);

		System.out.println("User Added at key : ---> " + model.add(bean));
	}

	private static void testNextPk() {
		SpaceModel model = new SpaceModel();

		System.out.println("Next Pk --> " + model.nextPk());
	}

}
