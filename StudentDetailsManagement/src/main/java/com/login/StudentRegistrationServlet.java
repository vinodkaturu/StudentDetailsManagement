package com.login;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class StudentRegistrationServlet
 */
@WebServlet("/check")
public class StudentRegistrationServlet extends HttpServlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		 out.println("<h1>welcome to servlet page </h1>");
		String sname = request.getParameter("tbName");
		String scourse= request.getParameter("tbCourse");
		String sadress = request.getParameter("tbAdress");
		String gender = request.getParameter("gender");
		String dob = request.getParameter("tbDob");
		String password = request.getParameter("tbPassword");
		
		Student s = new Student();
		s.setName(sname);
		s.setCourse(scourse);
		s.setAdress(sadress);
		s.setGender(gender);
		s.setDob(dob);
		s.setPassword(password);
		StudentRegistrationDao srd = new StudentRegistrationDao();
		boolean result = srd.registerStudent(s);
		if(result)
		{
			RequestDispatcher dispatcher = request.getRequestDispatcher("login.jsp");
			dispatcher.forward(request, response);
		}
		else
		{
			RequestDispatcher dispatcher = request.getRequestDispatcher("Failure.jsp");
             dispatcher.forward(request, response);
		}
		

		

		


	}

}
