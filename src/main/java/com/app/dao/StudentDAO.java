package com.app.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import com.app.model.Student;

public class StudentDAO {
    public static Connection getConnection() {Connection con = null;

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Driver Found");
			//con = DriverManager.getConnection("jdbc:mysql://localhost:3306/universitydb","root","root");
			//System.out.println("Connection Established");
			con = DriverManager.getConnection(
				    "jdbc:mysql://localhost:3306/universitydb?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true",
				    "root",
				    "root"
				);
			System.out.println("Connection Established");
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return con;
	}

	public static int insertResult(Student s) {
		int i = 0;
		try {
			Connection con = getConnection();
			PreparedStatement pstmt = con.prepareStatement(
			"insert into result values(?,?,?,?,?,?,?)");
			pstmt.setString(1, s.getPrn());
			pstmt.setString(2, s.getName());
			pstmt.setInt(3, s.getSub1());
			pstmt.setInt(4, s.getSub2());
			pstmt.setInt(5, s.getSub3());
			pstmt.setInt(6, s.getTotal());
			pstmt.setDouble(7, s.getPercentage());
			i = pstmt.executeUpdate();
			pstmt.close();
			con.close();

		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return i;
	}

	// Fetch Student Result
	public static Student getStudentResult(String prn) {
		Student s = null;
		try {
			Connection con = getConnection();
			PreparedStatement pstmt = con.prepareStatement("select * from result where prn=?");
			pstmt.setString(1, prn);
			ResultSet rs = pstmt.executeQuery();

			if(rs.next()) {
				s = new Student();
				s.setPrn(rs.getString(1));
				s.setName(rs.getString(2));
				s.setSub1(rs.getInt(3));
				s.setSub2(rs.getInt(4));
				s.setSub3(rs.getInt(5));
				s.setTotal(rs.getInt(6));
				s.setPercentage(rs.getDouble(7));
			}
			rs.close();
			pstmt.close();
			con.close();

		}
		catch(Exception e) {
			e.printStackTrace();
		}

		return s;
	}
}
