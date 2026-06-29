<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
pageEncoding="ISO-8859-1"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.wipro.payroll.bean.PayrollBean"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<%
ArrayList<PayrollBean> allBeans = (ArrayList<PayrollBean>) request.getAttribute("payrollBeans");
if (allBeans == null || allBeans.size() == 0) {
%>
<h2>No matching schedules exists! Please try again!</h2>
<%
} else {
%>
<table border="1">
<tr>
<th>Record Id</th>
<th>Employee Name</th>
<th>Department</th>
<th>Payment Date</th>
<th>Salary</th>
<th>Designation</th>
<th>Remarks</th>
</tr>
<%
for (PayrollBean p : allBeans) {
%>
<tr>
<td><%=p.getRecordId()%></td>
<td><%= p.getEmployeeName() %></td>
<td><%=p.getDepartment()%></td>
<td><%=p.getPaymentDate()%></td>
<td><%=p.getSalary()%></td>
<td><%=p.getDesignation()%></td>
<td><%=p.getRemarks()%></td>
</tr>
<%
}
%>
</table>
<%
}
%>
</body>
</html>