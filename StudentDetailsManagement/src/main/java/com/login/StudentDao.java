package com.login;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class StudentDao {
    public Student studentDetails(Student sd )
    {
    	Student stu = null;
    	try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			//Connection con = DriverManager.getConnection("jdbc:mysql:localhost:3306/july11","root","admin");
			Connection con= DriverManager.getConnection("jdbc:mysql://localhost:3306/july11","root","admin");

			PreparedStatement st = con.prepareStatement("select sname,scourse,saddress,gender,Dob,password from studentlogin where sname=? ");
			st.setString(1, sd.getName());
			 stu = new Student();
			
			ResultSet result = st.executeQuery();
			if(result.next())
			{
				stu.setName(result.getString("sname"));
				stu.setCourse(result.getString("scourse"));
				stu.setAdress(result.getString("saddress"));
				stu.setDob(result.getString("Dob"));
				stu.setGender(result.getNString("gender"));
				stu.setPassword(result.getString("password"));
             return stu;
             
			}
			
			
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    	
    	return null;
    }
    
    
}
