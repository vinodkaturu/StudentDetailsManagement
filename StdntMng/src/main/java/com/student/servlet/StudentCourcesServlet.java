package com.student.servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.cource.Course;
import com.student.dao.StudentDAO;

/**
 * Servlet implementation class StudentCourcesServlet
 */
@WebServlet("/StudentCourcesServlet")
public class StudentCourcesServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
   

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		
		StudentDAO dao=new StudentDAO();		
		List<Course> list=dao.getCources();		
		request.setAttribute("list", list);
		RequestDispatcher rs=request.getRequestDispatcher("courseList.jsp");
		rs.forward(request, response);
		
		
		
	}




}
