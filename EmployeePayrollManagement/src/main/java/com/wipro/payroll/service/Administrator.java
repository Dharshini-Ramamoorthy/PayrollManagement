package com.wipro.payroll.service;

import java.sql.Date;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;
import java.time.Instant;


import com.wipro.payroll.bean.PayrollBean;
import com.wipro.payroll.dao.PayrollDAO;
import com.wipro.payroll.util.InvalidInputException;

public class Administrator {
	PayrollDAO payrollDAO = new PayrollDAO();
	public String addRecord(PayrollBean payrollBean) throws InvalidInputException
	{
		if(payrollBean != null  && payrollBean.getEmployeeName() != null && payrollBean.getPaymentDate() != null)
		{
			if(payrollBean.getEmployeeName().length() >= 2)
			{
				LocalDate inputDate = Instant.ofEpochMilli(payrollBean.getPaymentDate().getTime())
				        .atZone(ZoneId.systemDefault())
				        .toLocalDate();


		                
		        LocalDate today = LocalDate.now();

		        // Direct calendar day comparison
		        if(! (inputDate.isAfter(today))){
		        	if(!(payrollDAO.recordExists(payrollBean.getEmployeeName(), new Date(payrollBean.getPaymentDate().getTime()))))
		        	{
		        		String recordID = payrollDAO.generateRecordID(payrollBean.getEmployeeName(), new Date(payrollBean.getPaymentDate().getTime()));
		        		payrollBean.setRecordId(recordID);
		        		return payrollDAO.createRecord(payrollBean);
		        		
		    
		        	}
		        	return "ALREADY EXISTS";
		        		
		        	} return "INVALID DATE!";
		        
			} return "INVALID EMPLOYEE NAME";
		}  throw new InvalidInputException();
	}
	public PayrollBean viewRecord(String employeeName, Date paymentDate)
	{
		return payrollDAO.fetchRecord(employeeName, paymentDate);
	}
	public List<PayrollBean> viewAllRecords(){
		return payrollDAO.fetchAllRecords();
	}

	

}
