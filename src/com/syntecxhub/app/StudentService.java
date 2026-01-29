package com.syntecxhub.app;

import java.util.ArrayList;
import java.util.List;

public class StudentService {

	private List<Student> students = new ArrayList<Student>();
	
	public void addStudent(Student student)
	{
		for (Student s : students) {
            if (s.getId() == student.getId()) 
            {
                throw new IllegalArgumentException("Duplicate ID not allowed.");
            }
		} 
		students.add(student);
		System.out.println("Student added successfully......");
	}
	
	public void viewAllStudents()
	{
		if(students.isEmpty())
		{
			System.out.println("No students found.....");
			return;
		}
		
		System.out.println("\n ID	Name		Age		Course");
		System.out.println("----------------------------------------");
		for(Student s : students)
		{
			System.out.println(s);
		}
	}
	
	public Student findById(int id)throws StudentNotFoundException
	{
		for(Student s : students)
		{
			if(s.getId() == id)
			{
				return s;
			}
		}
		throw new StudentNotFoundException("Student ID " + id + " not found.");
	}
	
	public void deleteStudent(int id)throws StudentNotFoundException
	{
		Student student = findById(id);
		
		if(student != null)
		{
			students.remove(student);
			System.out.println("Student record deleted successfully......");
		}
		else
		{
			System.out.println("Student not found for given id..." + id);
		}
	}
}
