<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="com.login.Student" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h1>StudentDetails</h1>
<%
Student stu = (Student)request.getAttribute("Student");
%>
Studentname : <%=stu.getName() %><br/>
StudentCourse: <%=stu.getCourse() %><br/>
StudentAddres: <%=stu.getAdress() %><br/>
StudentGender: <%=stu.getGender() %><br/>
StudentDob: <%=stu.getDob() %><br/>
<br>
<a href="StudentRegistration.jsp">click here to register for another student</a>
<br>
<a href="login.jsp">logout</a>
</body>
</html>