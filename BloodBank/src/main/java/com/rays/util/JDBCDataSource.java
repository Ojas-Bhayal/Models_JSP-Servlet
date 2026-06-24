package com.rays.util;

import java.beans.PropertyVetoException;
import java.sql.Connection;
import java.util.ResourceBundle;

import com.mchange.v2.c3p0.ComboPooledDataSource;

public final class JDBCDataSource {
	private static JDBCDataSource jdbc = null;
	private static ComboPooledDataSource cpds = null;
	private static ResourceBundle rb = ResourceBundle.getBundle("com.rays.bundle.system");
	
	private JDBCDataSource() {
		try {
			cpds = new ComboPooledDataSource();
			cpds.setDriverClass(rb.getString("driver"));
			cpds.setJdbcUrl(rb.getString("url"));
			cpds.setUser(rb.getString("username"));
			cpds.setPassword(rb.getString("password"));
			
			cpds.setMinPoolSize(10);
			cpds.setMaxPoolSize(30);
			cpds.setInitialPoolSize(10);
			cpds.setAcquireIncrement(5);
		}catch (PropertyVetoException e) {
			e.printStackTrace();
		}
	}
	
	private static JDBCDataSource getInstance() {
		try {
			if (jdbc == null) {
				jdbc = new JDBCDataSource();
			}
		}catch (Exception e) {
			e.printStackTrace();
		}
		return jdbc;
	}
	
	public static Connection getConnection() {
		try {
			return getInstance().cpds.getConnection();
		}catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	
	public static void closeConnection(Connection conn) {
		if (conn != null) {
			try {
				conn.close();
			}catch (Exception e) {
				e.printStackTrace();
			}
		}
	}
}
