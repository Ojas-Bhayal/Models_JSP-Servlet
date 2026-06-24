package com.rays.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.rays.bean.BloodBean;
import com.rays.util.JDBCDataSource;

public class BloodModel {

	public int nextPk() {
		int pk = 0;
		Connection conn = null;
		try {
			conn = JDBCDataSource.getConnection();
			PreparedStatement pstmt = conn.prepareStatement("SELECT MAX(bloodBankId) from bank");
			ResultSet rs = pstmt.executeQuery();
			while (rs.next()) {
				pk = rs.getInt(1);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return pk + 1;
	}

	public int add(BloodBean bean) {
		int pk = nextPk();
		Connection conn = null;
		try {
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);
			PreparedStatement pstmt = conn.prepareStatement("INSERT INTO bank VALUES (?,?,?,?)");
			pstmt.setLong(1, pk);
			pstmt.setString(2, bean.getBloodGroup());
			pstmt.setInt(3, bean.getUnitsAvailable());
			pstmt.setString(4, bean.getLocation());

			pstmt.executeUpdate();
			conn.commit();
		} catch (Exception e) {
			try {
				conn.rollback();
			} catch (Exception e1) {
				e1.printStackTrace();
			}
			e.printStackTrace();
		}
		return pk;
	}

	public long update(BloodBean bean) {
		Connection conn = null;
		try {
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);
			PreparedStatement pstmt = conn.prepareStatement(
					"UPDATE bank SET bloodGroup = ?, unitsAvailable = ?, location = ? WHERE bloodBankId = ?");

			pstmt.setString(1, bean.getBloodGroup());
			pstmt.setInt(2, bean.getUnitsAvailable());
			pstmt.setString(3, bean.getLocation());
			pstmt.setLong(4, bean.getBloodBankId());
			pstmt.executeUpdate();
			conn.commit();
		} catch (Exception e) {
			try {
				conn.rollback();
			} catch (Exception e1) {
				e1.printStackTrace();
			}
			e.printStackTrace();
		}
		return bean.getBloodBankId();
	}

	public long delete(BloodBean bean) {
		Connection conn = null;
		try {
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);
			PreparedStatement pstmt = conn.prepareStatement("DELETE FROM bank WHERE bloodBankId = ?");

			pstmt.setLong(1, bean.getBloodBankId());
			pstmt.executeUpdate();
			conn.commit();
		} catch (Exception e) {
			try {
				conn.rollback();
			} catch (Exception e1) {
				e1.printStackTrace();
			}
			e.printStackTrace();
		}
		return bean.getBloodBankId();
	}

	public List<BloodBean> search(BloodBean bean, int pageNo, int pageSize) {
		List<BloodBean> list = new ArrayList<BloodBean>();
		Connection conn = null;
		try {
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);
			StringBuffer sb = new StringBuffer("SELECT * FROM bank WHERE 1 = 1");
			if (bean != null) {
				if (bean.getBloodBankId() > 0) {
					sb.append(" AND bloodBankId = " + bean.getBloodBankId());
				}
				if (bean.getBloodGroup() != null && bean.getBloodGroup().length() > 0) {
					sb.append(" AND bloodGroup LIKE '" + bean.getBloodGroup() + "%'");
				}
				if (bean.getLocation() != null && bean.getLocation().length() > 0) {
					sb.append(" AND location LIKE '" + bean.getLocation() + "%'");
				}
			}

			if (pageSize > 0) {
				int index = 0;
				index = (pageNo - 1) * pageSize;
				sb.append(" LIMIT " + index + " , " + pageSize);
			}

			System.out.println("SQL ======> " + sb.toString());
			PreparedStatement pstmt = conn.prepareStatement(sb.toString());
			ResultSet rs = pstmt.executeQuery();
			conn.commit();
			bean = null;
			while (rs.next()) {
				bean = new BloodBean();
				bean.setBloodBankId(rs.getInt(1));
				bean.setBloodGroup(rs.getString(2));
				bean.setUnitsAvailable(rs.getInt(3));
				bean.setLocation(rs.getString(4));
				list.add(bean);
			}

		} catch (Exception e) {
			try {
				conn.rollback();
			} catch (Exception e1) {
				e1.printStackTrace();
			}
			e.printStackTrace();
		}
		return list;
	}
}
