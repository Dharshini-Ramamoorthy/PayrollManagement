package com.wipro.payroll.servlets;

import java.io.IOException;
import java.sql.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import com.wipro.payroll.bean.PayrollBean;
import com.wipro.payroll.service.Administrator;
import com.wipro.payroll.util.InvalidInputException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet("/MainServlet")
public class MainServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public MainServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
    public String addRecord(HttpServletRequest request)
    { Administrator administrator = new Administrator();
    	PayrollBean payrollBean = new PayrollBean();
    	payrollBean.setEmployeeName(request.getParameter("name"));
    	payrollBean.setDepartment(request.getParameter("dept"));
    	SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
        formatter.setLenient(false);
        Date paymentDate = null;
		try {
			paymentDate = new Date( formatter.parse(request.getParameter("date")).getTime());
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    	payrollBean.setPaymentDate(paymentDate);
    	payrollBean.setSalary(Integer.parseInt(request.getParameter("salary")));
    	payrollBean.setDesignation(request.getParameter("desg"));
    	payrollBean.setRemarks(request.getParameter("remarks"));
    	try {
			return administrator.addRecord(payrollBean);
		} catch (InvalidInputException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
    }
    public PayrollBean viewRecord(HttpServletRequest request)
    {  Administrator administrator = new Administrator();
       String name = request.getParameter("name");

    		   SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
       formatter.setLenient(false);
       Date paymentDate = null;
		try {
			paymentDate = new Date( formatter.parse(request.getParameter("date")).getTime());
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return administrator.viewRecord(name,new Date(paymentDate.getTime()));
    }
    public List<PayrollBean> viewAllRecords(HttpServletRequest request){
    	 Administrator administrator = new Administrator();
    	 return administrator.viewAllRecords();
    	
    }
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String operation = request.getParameter("operation");
		if(operation.equals("newRecord")) {
	        if(addRecord(request).length() == 12)
	        {
	        	response.sendRedirect("success.html");
	        }else {
	        	response.sendRedirect("error.html");
	        }
		}else if(operation.equals("viewRecord"))
		{ PayrollBean payrollBean = viewRecord(request);
			if(payrollBean != null)
			{  request.setAttribute("payrollBean", payrollBean);
				
				
			} RequestDispatcher rd = request.getRequestDispatcher("/displayPayroll.jsp");
			rd.forward(request, response);
		}else if(operation.equals("viewAllRecords"))
		{ List<PayrollBean> payrollBeans = viewAllRecords(request);
		if(payrollBeans.size() != 0 )
		{  request.setAttribute("payrollBeans", payrollBeans);
			
			
		} RequestDispatcher rd = request.getRequestDispatcher("/displayAllPayrolls.jsp");
		rd.forward(request, response);
	}
	}

}
