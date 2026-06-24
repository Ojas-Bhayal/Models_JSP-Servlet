package com.rays.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import com.rays.bean.SpaceBean;
import com.rays.util.JDBCDataSource;

public class SpaceModel {

	public int nextPk() {
		int pk = 0;
		Connection conn = null;
		try {
			conn = JDBCDataSource.getConnection();
			PreparedStatement pstmt = conn.prepareStatement("SELECT MAX(id) from space");
			ResultSet rs = pstmt.executeQuery();
			while (rs.next()) {
				pk = rs.getInt(1);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return pk + 1;
	}

	public int add(SpaceBean bean) {
		int pk = nextPk();
		Connection conn = null;
		try {
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);
			PreparedStatement pstmt = conn.prepareStatement("INSERT INTO space VALUES (?,?,?,?,?)");
			pstmt.setLong(1, pk);
			pstmt.setString(2, bean.getSpaceName());
			pstmt.setString(3, bean.getLocation());
			pstmt.setInt(4, bean.getCapacity());
			pstmt.setDouble(5, bean.getRent());
			pstmt.executeUpdate();
			conn.commit();
		} catch (Exception e) {
			try {
				conn.rollback();
			} catch (SQLException e1) {
				e1.printStackTrace();
			}
			e.printStackTrace();
		}

		return pk;
	}

	public long update(SpaceBean bean) {
		Connection conn = null;
		try {
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);
			PreparedStatement pstmt = conn.prepareStatement(
					"UPDATE space SET spaceName = ?, location = ?, capacity = ?, rent = ? WHERE id = ?");

			pstmt.setString(1, bean.getSpaceName());
			pstmt.setString(2, bean.getLocation());
			pstmt.setInt(3, bean.getCapacity());
			pstmt.setDouble(4, bean.getRent());
			pstmt.setLong(5, bean.getId());
			pstmt.executeUpdate();
			conn.commit();
		} catch (Exception e) {
			try {
				conn.rollback();
			} catch (SQLException e1) {
				e1.printStackTrace();
			}
			e.printStackTrace();
		}
		return bean.getId();
	}

	public void delete(SpaceBean bean) {
		Connection conn = null;
		try {
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);
			PreparedStatement pstmt = conn.prepareStatement("delete from space where id = ?");

			pstmt.setLong(1, bean.getId());
			int i = pstmt.executeUpdate(); // If user not present in the database we have to throw exception from our
											// side
			conn.commit();
			if (i == 0) {
				throw new SQLException("User not Present");
			} else {
				System.out.println("Policy No : " + bean.getId() + " Deleted ");
			}
		} catch (Exception e) {
			try {
				conn.rollback();
			} catch (SQLException e1) {
				e1.printStackTrace();
			}
			e.printStackTrace();
		}
	}

	public List<SpaceBean> search(SpaceBean bean, int pageNo, int pageSize) {
		List<SpaceBean> list = new ArrayList<SpaceBean>();
		Connection conn = null;
		StringBuffer sb = new StringBuffer("SELECT * FROM space WHERE 1 = 1");
		try {
			conn = JDBCDataSource.getConnection();
			if (bean != null) {
				if (bean.getId() > 0) {
					sb.append(" AND policyId = " + bean.getId());
				}
				if (bean.getSpaceName() != null && bean.getSpaceName().length() > 0) {
					sb.append(" AND spaceName LIKE '" + bean.getSpaceName() + "%'");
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
				bean = new SpaceBean();
				bean.setId(rs.getInt(1));
				bean.setSpaceName(rs.getString(2));
				bean.setLocation(rs.getString(3));
				bean.setCapacity(rs.getInt(4));
				bean.setRent(rs.getDouble(5));
				list.add(bean);
			}

			Iterator<SpaceBean> it = list.iterator();
			while (it.hasNext()) {
				bean = it.next();
				System.out.println("ID : " + bean.getId());
				System.out.println("Name : " + bean.getSpaceName());
				System.out.println("Location : " + bean.getLocation());
				System.out.println("Capacity : " + bean.getCapacity());
				System.out.println("Rent : " + bean.getRent());
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

}
