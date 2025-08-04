package com.login;

public class Student {
private String name;
private String course;
private String adress;
private String Gender;
private String dob;
private String password;
public  String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public String getCourse() {
	return course;
}
public void setCourse(String course) {
	this.course = course;
}
public String getAdress() {
	return adress;
}
public void setAdress(String adress) {
	this.adress = adress;
}
public String getGender() {
	return Gender;
}
public void setGender(String gender) {
	Gender = gender;
}
public String getDob() {
	return dob;
}
public void setDob(String dob) {
	this.dob = dob;
}
public String getPassword() {
	return password;
}
public void setPassword(String password) {
	this.password = password;
}
public Student() {
	super();
	// TODO Auto-generated constructor stub
}
public Student(String name, String course, String adress, String gender, String dob, String password) {
	super();
	this.name = name;
	this.course = course;
	this.adress = adress;
	Gender = gender;
	this.dob = dob;
	this.password = password;
}

}
