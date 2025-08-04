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
 * Servlet implementation class StudentLoginServlet
 */
@WebServlet("/login")
public class StudentLoginServlet extends HttpServlet {
	
       
    
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		out.println("welcome to servlet page");
	String name =	request.getParameter("tbName");
		 String  password =request.getParameter("tbPassword");
		 
		 Student s1 = new Student();
		 s1.setName(name);
		 s1.setPassword(password);
		 
		 StudentLoginDao sld = new StudentLoginDao();
		 boolean sl = sld.studentlogin(s1);
		 if(sl)
		 {
			 RequestDispatcher dispatcher = request.getRequestDispatcher("loginsucces.jsp");
			 dispatcher.forward(request, response);
		 }
		 else
		 {
			 RequestDispatcher dispatcher = request.getRequestDispatcher("error.jsp");
			 dispatcher.forward(request, response);
		 }
	}

}
