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
 * Servlet implementation class StudentDetailsServlet
 */
@WebServlet("/details")
public class StudentDetailsServlet extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		   String name = request.getParameter("tbName");
		
		Student s = new Student();
		    s.setName(name);
	
		 StudentDao sdo = new StudentDao();
		 Student details = sdo.studentDetails(s);
		 System.out.println(details);
		 if(details != null)
		 {
			 request.setAttribute("Student", details);
			 RequestDispatcher dispatcher = request.getRequestDispatcher("sdetails.jsp");
			 dispatcher.forward(request, response);
		 }
		 else
		 {
			 RequestDispatcher dispatcher = request.getRequestDispatcher("login.jsp");
			 dispatcher.forward(request, response);
		 }
	}

}
