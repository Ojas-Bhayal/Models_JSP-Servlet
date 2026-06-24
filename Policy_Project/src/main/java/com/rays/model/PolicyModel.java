package com.rays.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import com.rays.bean.PolicyBean;
import com.rays.util.JDBCDataSource;

public class PolicyModel {

	public int nextPk() {
		int pk = 0;
		Connection conn = null;
		try {
			conn = JDBCDataSource.getConnection();
			PreparedStatement pstmt = conn.prepareStatement("SELECT MAX(policyId) from policies");
			ResultSet rs = pstmt.executeQuery();
			while (rs.next()) {
				pk = rs.getInt(1);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return pk + 1;
	}

	public int add(PolicyBean bean) {
		int pk = nextPk();
		Connection conn = null;
		try {
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);
			PreparedStatement pstmt = conn.prepareStatement("INSERT INTO policies VALUES (?,?,?,?)");
			pstmt.setLong(1, pk);
			pstmt.setString(2, bean.getPolicyCode());
			pstmt.setLong(3, bean.getPolicyAmount());
			pstmt.setDate(4, new java.sql.Date(bean.getPolicyDate().getTime()));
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

	public long update(PolicyBean bean) {
		Connection conn = null;
		try {
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);
			PreparedStatement pstmt = conn.prepareStatement(
					"UPDATE policies SET policyCode = ?, policyAmount = ?, policyDate = ? WHERE policyId = ?");

			pstmt.setString(1, bean.getPolicyCode());
			pstmt.setLong(2, bean.getPolicyAmount());
			pstmt.setDate(3, new java.sql.Date(bean.getPolicyDate().getTime()));
			pstmt.setLong(4, bean.getPolicyId());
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
		return bean.getPolicyId();
	}

	public void delete(PolicyBean bean) {
		Connection conn = null;
		try {
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);
			PreparedStatement pstmt = conn.prepareStatement("delete from policies where policyId = ?");

			pstmt.setLong(1, bean.getPolicyId());
			int i = pstmt.executeUpdate(); // If user not present in the database we have to throw exception from our
											// side
			conn.commit();
			if (i == 0) {
				throw new SQLException("User not Present");
			} else {
				System.out.println("Policy No : " + bean.getPolicyId() + " Deleted ");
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

	public List<PolicyBean> search(PolicyBean bean, int pageNo, int pageSize) {
		List<PolicyBean> list = new ArrayList<PolicyBean>();
		Connection conn = null;
		StringBuffer sb = new StringBuffer("SELECT * FROM policies WHERE 1 = 1");
		try {
			conn = JDBCDataSource.getConnection();
			if (bean != null) {
				if (bean.getPolicyId() > 0) {
					sb.append(" AND policyId = " + bean.getPolicyId());
				}
				if (bean.getPolicyCode() != null && bean.getPolicyCode().length() > 0) {
					sb.append(" AND policyCode LIKE '" + bean.getPolicyCode() + "%'");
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
				bean = new PolicyBean();
				bean.setPolicyId(rs.getLong(1));
				bean.setPolicyCode(rs.getString(2));
				bean.setPolicyAmount(rs.getInt(3));
				bean.setPolicyDate(rs.getDate(4));
				list.add(bean);
			}

			Iterator<PolicyBean> it = list.iterator();
			while (it.hasNext()) {
				bean = it.next();
				System.out.println("ID : " + bean.getPolicyId());
				System.out.println("Code : " + bean.getPolicyCode());
				System.out.println("Amount : " + bean.getPolicyAmount());
				System.out.println("Date : " + bean.getPolicyDate());
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

}
