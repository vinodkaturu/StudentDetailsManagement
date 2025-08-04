package com.login;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class StudentLoginDao {
public boolean  studentlogin(Student s1)
{
try {
	Class.forName("com.mysql.cj.jdbc.Driver");
	Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/july11","root","admin");
	PreparedStatement st = con.prepareStatement("select * from studentlogin where sname=? and password =? ");
	st.setString(1, s1.getName());
	st.setString(2, s1.getPassword());
	 ResultSet query = st.executeQuery();
	 if(query.next())
	 {
		 return true;
	 }
	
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
