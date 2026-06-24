package com.rays.test;

import com.rays.model.UserModel;

public class TestUserModel {
	public static void main(String[] args) {
		testNextPk();
	}

	private static void testNextPk() {
		UserModel model = new UserModel();

		int i = model.nextPk();
		System.out.println(" Next pk  is "+i);

	}

}
