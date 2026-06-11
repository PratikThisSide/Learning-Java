package com.bank.dao;

import java.sql.*;

import com.bank.pojo.Account;
import com.bank.util.ConnectionUtil;

public class AccountDAO {

	public void insert(Account a) {

		try {

			Connection con =
					ConnectionUtil.getConnection();

			PreparedStatement pstmt =
					con.prepareStatement(
					"insert into account values(?,?,?)");

			pstmt.setInt(1, a.getAccNo());
			pstmt.setString(2, a.getName());
			pstmt.setDouble(3, a.getBalance());

			pstmt.executeUpdate();

			System.out.println("Account Created");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void view(int accNo) {

		try {

			Connection con =
					ConnectionUtil.getConnection();

			PreparedStatement pstmt =
					con.prepareStatement(
					"select * from account where acc_no=?");

			pstmt.setInt(1, accNo);

			ResultSet rs =
					pstmt.executeQuery();

			while (rs.next()) {

				System.out.println(
						rs.getInt("acc_no"));

				System.out.println(
						rs.getString("name"));

				System.out.println(
						rs.getDouble("balance"));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void viewAll() {

		try {

			Connection con =
					ConnectionUtil.getConnection();

			Statement stmt =
					con.createStatement();

			ResultSet rs =
					stmt.executeQuery(
					"select * from account");

			while (rs.next()) {

				System.out.println(
						rs.getInt(1) + " "
						+ rs.getString(2) + " "
						+ rs.getDouble(3));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void update(int accNo,
			double balance) {

		try {

			Connection con =
					ConnectionUtil.getConnection();

			PreparedStatement pstmt =
					con.prepareStatement(
					"update account set balance=? where acc_no=?");

			pstmt.setDouble(1, balance);
			pstmt.setInt(2, accNo);

			pstmt.executeUpdate();

			System.out.println("Updated");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void delete(int accNo) {

		try {

			Connection con =
					ConnectionUtil.getConnection();

			PreparedStatement pstmt =
					con.prepareStatement(
					"delete from account where acc_no=?");

			pstmt.setInt(1, accNo);

			pstmt.executeUpdate();

			System.out.println("Deleted");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}	