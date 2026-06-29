package com.wipro.payroll.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import com.wipro.payroll.bean.PayrollBean;
import com.wipro.payroll.util.DBUtil;

public class PayrollDAO {
	Connection con = DBUtil.getDBConnection();

	public String createRecord(PayrollBean payrollBean) {
		try {
			PreparedStatement pst = con.prepareStatement("INSERT INTO PAYROLL_TB VALUES (?,?,?,?,?,?,?)");
			pst.setString(1, payrollBean.getRecordId());
			pst.setString(2, payrollBean.getEmployeeName());
			pst.setString(3, payrollBean.getDesignation());
			pst.setDate(4, new Date(payrollBean.getPaymentDate().getTime()));
			pst.setInt(5, payrollBean.getSalary());
			pst.setString(6, payrollBean.getDepartment());
			pst.setString(7, payrollBean.getRemarks());
			int row = pst.executeUpdate();
			if (row == 1) {
				return payrollBean.getRecordId();
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "FAIL";

	}

	public PayrollBean fetchRecord(String employeeName, Date paymentDate) {
		try {
			PreparedStatement pst = con
					.prepareStatement("SELECT * FROM PAYROLL_TB WHERE EMPLOYEENAME = ? AND PAYMENT_DATE = ?");
			pst.setString(1, employeeName);
			pst.setDate(2, new Date(paymentDate.getTime()));
			ResultSet rs = pst.executeQuery();
			if (rs.next()) {
				PayrollBean _payrollBean = new PayrollBean();
				_payrollBean.setRecordId(rs.getString(1));
				_payrollBean.setEmployeeName(rs.getString(2));
				_payrollBean.setDesignation(rs.getString(3));
				_payrollBean.setPaymentDate(rs.getDate(4));
				_payrollBean.setSalary(rs.getInt(5));
				_payrollBean.setDepartment(rs.getString(6));
				_payrollBean.setRemarks(rs.getString(7));
				return _payrollBean;
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;

	}

	public String generateRecordID(String employeeName, Date paymentDate) {
		DateFormat format = new SimpleDateFormat("yyyyMMdd");
		String temp = format.format(paymentDate);
		PreparedStatement pst;
		try {
			pst = con.prepareStatement("SELECT PAYROLL_SEQ.NEXTVAL FROM DUAL");
			ResultSet rs = pst.executeQuery();
			if (rs.next()) {
				return temp + employeeName.substring(0, 2).toUpperCase() + rs.getString(1);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;

	}

	public boolean recordExists(String employeeName, Date paymentDate) {
		try {
			PreparedStatement pst = con
					.prepareStatement("SELECT * FROM PAYROLL_TB WHERE EMPLOYEENAME = ? AND PAYMENT_DATE = ?");
			pst.setString(1, employeeName);
			pst.setDate(2, new Date(paymentDate.getTime()));
			ResultSet rs = pst.executeQuery();
			if (rs.next())
				return true;

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return false;

	}

	public List<PayrollBean> fetchAllRecords() {
		ArrayList payrolls = new ArrayList<>();
		try {
			PreparedStatement pst = con.prepareStatement("SELECT * FROM PAYROLL_TB");
			ResultSet rs = pst.executeQuery();
			while (rs.next()) {
				PayrollBean _payrollBean = new PayrollBean();
				_payrollBean.setRecordId(rs.getString(1));
				_payrollBean.setEmployeeName(rs.getString(2));
				_payrollBean.setDesignation(rs.getString(3));
				_payrollBean.setPaymentDate(rs.getDate(4));
				_payrollBean.setSalary(rs.getInt(5));
				_payrollBean.setDepartment(rs.getString(6));
				_payrollBean.setRemarks(rs.getString(7));
				payrolls.add(_payrollBean);

			}

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return payrolls;

	}

}
