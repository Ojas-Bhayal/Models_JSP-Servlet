package com.rays.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import com.rays.bean.ExamBean;
import com.rays.util.JDBCDataSource;

public class ExamModel {

	public int nextPk() {
		int pk = 0;
		Connection conn = null;
		try {
			conn = JDBCDataSource.getConnection();
			PreparedStatement pstmt = conn.prepareStatement("SELECT MAX(id) from exam");
			ResultSet rs = pstmt.executeQuery();
			while (rs.next()) {
				pk = rs.getInt(1);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return pk + 1;
	}

	public int add(ExamBean bean) {
		int pk = nextPk();
		Connection conn = null;
		try {
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);
			PreparedStatement pstmt = conn.prepareStatement("INSERT INTO exam VALUES (?,?,?,?,?)");
			pstmt.setInt(1, pk);
			pstmt.setString(2, bean.getExamName());
			pstmt.setDate(3, new java.sql.Date(bean.getDate().getTime()));
			pstmt.setString(4, bean.getTotalMarks());
			pstmt.setString(5, bean.getDuration());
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

	public long update(ExamBean bean) {
		Connection conn = null;
		try {
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);
			PreparedStatement pstmt = conn.prepareStatement(
					"UPDATE exam SET getExamName = ?, date = ?, totalMarks = ?, duration = ? WHERE id = ?");

			pstmt.setString(2, bean.getExamName());
			pstmt.setDate(3, new java.sql.Date(bean.getDate().getTime()));
			pstmt.setString(4, bean.getTotalMarks());
			pstmt.setString(5, bean.getDuration());
			pstmt.setInt(1, bean.getId());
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

	public void delete(ExamBean bean) {
		Connection conn = null;
		try {
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);
			PreparedStatement pstmt = conn.prepareStatement("delete from exam where id = ?");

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

	public List<ExamBean> search(ExamBean bean, int pageNo, int pageSize) {
		List<ExamBean> list = new ArrayList<ExamBean>();
		Connection conn = null;
		StringBuffer sb = new StringBuffer("SELECT * FROM exam WHERE 1 = 1");
		try {
			conn = JDBCDataSource.getConnection();
			if (bean != null) {
				if (bean.getId() > 0) {
					sb.append(" AND id = " + bean.getId());
				}
				if (bean.getExamName() != null && bean.getExamName().length() > 0) {
					sb.append(" AND getExamName LIKE '" + bean.getExamName() + "%'");
				}
				if (bean.getTotalMarks() != null && bean.getTotalMarks().length() > 0) {
					sb.append(" AND totalMarks = " + bean.getTotalMarks());
				}
				if (bean.getDuration() != null && bean.getDuration().length() > 0) {
					sb.append(" AND duration = " + bean.getDuration());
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
				bean = new ExamBean();
				bean.setId(rs.getInt(1));
				bean.setExamName(rs.getString(2));
				bean.setDate(rs.getDate(3));
				bean.setTotalMarks(rs.getString(4));
				bean.setDuration(rs.getString(5));
				list.add(bean);
			}

			Iterator<ExamBean> it = list.iterator();
			while (it.hasNext()) {
				bean = it.next();
				System.out.println("ID : " + bean.getId());
				System.out.println("Exam Name : " + bean.getExamName());
				System.out.println("Date : " + bean.getDate());
				System.out.println("Total Marks : " + bean.getTotalMarks());
				System.out.println("Duration : " + bean.getDuration());
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	public ExamBean findByPk(int pk) throws Exception {
		Connection conn = null;
		ExamBean bean = null;
		try {
			conn = JDBCDataSource.getConnection();

			PreparedStatement pstmt = conn.prepareStatement("select * from exam where id = ?");

			pstmt.setInt(1, pk);

			ResultSet rs = pstmt.executeQuery();

			

			while (rs.next()) {
				bean = new ExamBean();
				bean.setId(rs.getInt(1));
				bean.setExamName(rs.getString(2));
				bean.setDate(rs.getDate(3));
				bean.setTotalMarks(rs.getString(4));
				bean.setDuration(rs.getString(5));
			}
			pstmt.close();
		} catch (Exception e) {
			conn.close();
			
			e.printStackTrace();
		}
		return bean;
	}

}
