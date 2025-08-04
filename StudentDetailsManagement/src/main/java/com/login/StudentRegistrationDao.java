package com.login;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class StudentRegistrationDao {
public boolean registerStudent(Student s)
{
	try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con= DriverManager.getConnection("jdbc:mysql://localhost:3306/july11","root","admin");
		         PreparedStatement st = con.prepareStatement("insert into studentlogin values(?,?,?,?,?,?)");
		          st.setString(1, s.getName());
		          st.setString(2, s.getCourse());
		          st.setString(3, s.getAdress());
                  st.setString(4, s.getGender());
		          st.setString(5, s.getDob());
		          st.setString(6, s.getPassword());
		          int result= st.executeUpdate();
		          
		          if (result>0)
		        	  return true;
		          st.close();
		          con.close();
	} catch (ClassNotFoundException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
		
	return false;
	

}
}
