package com.nit;
import java.io.Serializable;
public class Student implements Serializable
{
	private String sname;
	private String course;
	public Student() {
		super();
	}
	public String getSname() {
		return sname;
	}
	public void setSname(String sname) {
		this.sname = sname;
	}
	public String getCourse() {
		return course;
	}
	public void setCourse(String course) {
		this.course = course;
	}
	
	
	
}
