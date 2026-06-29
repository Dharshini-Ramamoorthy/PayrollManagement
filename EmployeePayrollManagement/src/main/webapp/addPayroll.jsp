<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<form action = "MainServlet" method = "post">
<input type="hidden" name="operation"
value="newRecord">
EMPLOYEE NAME :
<input type = "text" name = "name"/>
<br><br>
Department : 
<input type = "text" name = "dept"/>
<br><br>
Payment date:
<input type = "date" name = "date"/><br><br>
Salary:
<input type = "number" name = "salary"/><br><br>
Designation:
<input type = "text" name = "desg"/><br><br>
Remarks:
<input type = "text" name = "remarks"/><br><br>
<button type = "submit">submit</button>

</form>
</body>
</html>