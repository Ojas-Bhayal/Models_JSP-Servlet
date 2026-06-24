package com.rays.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.rays.bean.DonorBean;
import com.rays.util.JDBCDataSource;

public class DonorModel {
	public int nextPk() {
		int pk = 0;
		Connection conn = null;
		try {
			conn = JDBCDataSource.getConnection();

			PreparedStatement pstmt = conn.prepareStatement("SELECT MAX(id) from donor");
			ResultSet rs = pstmt.executeQuery();
			while (rs.next()) {
				pk = rs.getInt(1);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		JDBCDataSource.closeConnection(conn);
		return pk + 1;
	}

	public int add(DonorBean bean) {
		int pk = nextPk();
		Connection conn = null;
		try {
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);
			PreparedStatement pstmt = conn.prepareStatement("INSERT INTO donor VALUES (?,?,?,?,?)");

			pstmt.setInt(1, pk);
			pstmt.setString(2, bean.getName());
			pstmt.setString(3, bean.getBloodGroup());
			pstmt.setString(4, bean.getCity());
			pstmt.setString(5, bean.getMobileNo());

			pstmt.executeUpdate();
			conn.commit();
		} catch (Exception e) {
			e.printStackTrace();
		}
		JDBCDataSource.closeConnection(conn);
		return pk;
	}

	public int update(DonorBean bean) {
		Connection conn = null;
		try {
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);
			PreparedStatement pstmt = conn
					.prepareStatement("UPDATE donor SET name = ?, bloodGroup = ?, city = ?, mobileNo = ? WHERE id = ?");

			pstmt.setString(1, bean.getName());
			pstmt.setString(2, bean.getBloodGroup());
			pstmt.setString(3, bean.getCity());
			pstmt.setString(4, bean.getMobileNo());
			pstmt.setInt(5, bean.getId());
			int i = pstmt.executeUpdate();
			if (i == 0) {
				throw new SQLException("Please Enter Correct ID");
			} else {
				conn.commit();
				System.out.println("User Updated At Key -----> " + bean.getId());
				return bean.getId();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		JDBCDataSource.closeConnection(conn);
		return 0;
	}

	public int delete(DonorBean bean) {
		Connection conn = null;
		try {
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);
			PreparedStatement pstmt = conn.prepareStatement("DELETE FROM donor WHERE id = ?");

			pstmt.setInt(1, bean.getId());

			int i = pstmt.executeUpdate();
			if (i == 0) {
				throw new SQLException("User not Present");
			} else {
				conn.commit();
				System.out.println("User Deleted At Key -----> " + bean.getId());
				return bean.getId();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		JDBCDataSource.closeConnection(conn);
		return 0;
	}

	public List<DonorBean> findById(DonorBean bean) {
		Connection conn = null;
		List<DonorBean> list = new ArrayList<DonorBean>();
		try {
			conn = JDBCDataSource.getConnection();
			PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM donor WHERE id = ?");

			pstmt.setInt(1, bean.getId());

			ResultSet rs = pstmt.executeQuery();
			bean = null;
			while (rs.next()) {
				bean = new DonorBean();
				bean.setId(rs.getInt(1));
				bean.setName(rs.getString(2));
				bean.setBloodGroup(rs.getString(3));
				bean.setCity(rs.getString(4));
				bean.setMobileNo(rs.getString(5));
				list.add(bean);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		JDBCDataSource.closeConnection(conn);
		return list;
	}

	public List<DonorBean> search(DonorBean bean, int pageNo, int pageSize) {
		List<DonorBean> list = new ArrayList<DonorBean>();
		Connection conn = null;
		StringBuffer sb = new StringBuffer("SELECT * FROM donor WHERE 1 = 1");
		try {
			conn = JDBCDataSource.getConnection();
			if (bean != null) {
				if (bean.getId() > 0) {
					sb.append(" AND id = " + bean.getId());
				}
				if (bean.getName() != null && bean.getName().length() > 0) {
					sb.append(" AND name LIKE '" + bean.getName() + "%'");
				}
				if (bean.getCity() != null && bean.getCity().length() > 0) {
					sb.append(" AND city LIKE '" + bean.getCity() + "%'");
				}
				if (bean.getBloodGroup() != null && bean.getBloodGroup().length() > 0) {
					sb.append(" AND bloodGroup LIKE '" + bean.getBloodGroup() + "%'");
				}
				if (bean.getMobileNo() != null && bean.getMobileNo().length() > 0) {
					sb.append(" AND name LIKE '" + bean.getMobileNo() + "%'");
				}
			}
			if (pageSize > 0) {
				int index = 0;
				index = (pageNo - 1) * pageSize;
				sb.append(" LIMIT " + index + ", " + pageSize);
			}

			System.out.println("SQL Command ----> " + sb.toString());
			PreparedStatement pstmt = conn.prepareStatement(sb.toString());
			ResultSet rs = pstmt.executeQuery();
			bean = null;
			while (rs.next()) {
				bean = new DonorBean();
				bean.setId(rs.getInt(1));
				bean.setName(rs.getString(2));
				bean.setBloodGroup(rs.getString(3));
				bean.setCity(rs.getString(4));
				bean.setMobileNo(rs.getString(5));
				list.add(bean);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		JDBCDataSource.closeConnection(conn);
		return list;
	}
}
