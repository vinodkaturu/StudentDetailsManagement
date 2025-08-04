<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<h1 align="center">welcome to palle technologies</h1>
<%
 
out.println( "<h1>GoodMoring " + request.getParameter("tbName") + " you are sucessfully login </h1>");

%>
<a href="details?tbName=<%=request.getParameter("tbName") %>"> StudentDetails </a><br/>




</body>
</html>