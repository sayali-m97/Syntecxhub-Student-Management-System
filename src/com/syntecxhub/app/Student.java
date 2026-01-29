package com.syntecxhub.app;

public class Student {

	private int id;
	
	private String studentName;
	
	private int age;
	
	private String course;
	
	public Student() {
		// TODO Auto-generated constructor stub
	}

	public Student(int id, String studentName, int age, String course) {
		super();
		this.id = id;
		this.studentName = studentName;
		this.age = age;
		this.course = course;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getStudentName() {
		return studentName;
	}

	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getCourse() {
		return course;
	}

	public void setCourse(String course) {
		this.course = course;
	}

	@Override
	public String toString() {
		return "Student [id=" + id + ", studentName=" + studentName + ", age=" + age + ", course=" + course + "]";
	}
	
	
}
