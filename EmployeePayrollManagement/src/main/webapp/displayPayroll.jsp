<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="com.wipro.payroll.bean.PayrollBean" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%      PayrollBean payrollBean = (PayrollBean) request.getAttribute("payrollBean");
if(payrollBean != null) { 
%>
RECORD ID : 
<%= payrollBean.getRecordId() %>
<br><br>
Employee Name:
<%= payrollBean.getEmployeeName() %>
<br><br>
Payment Date:
<%= payrollBean.getPaymentDate() %>
<br><br>
Department:
<%= payrollBean.getDepartment() %>
<br><br>
Designation:
<%= payrollBean.getDesignation() %>
<br><br>
Salary:
<%= payrollBean.getSalary() %>
<br><br>
Remarks:
<%= payrollBean.getRemarks() %>
<br><br>
<% } else { %>
<h3>No matching records exists! Please try again!</h3>
<% } %>
</body>
</html>