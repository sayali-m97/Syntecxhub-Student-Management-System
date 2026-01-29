package com.syntecxhub.app;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		StudentService service = new StudentService();

		int choice = 0;

		do {
			try {
				System.out.println("========STUDENT MANAGEMENT SYSTEM=========");
				System.out.println("1. Add Student");
				System.out.println("2. View All Student");
				System.out.println("3. Update Student");
				System.out.println("4. Delete Student");
				System.out.println("5. Exit");
				System.out.println("===========================================");

				System.out.println("Enter Your Choice : ");
				choice = sc.nextInt();
				sc.nextLine();

				switch (choice) {
				case 1:
					System.out.println("Enter Id : ");
					int id = sc.nextInt();
					sc.nextLine();
					
					if(id <= 0)
					{
						throw new IllegalArgumentException("ID must be positive.....");
					}

					System.out.println("Enter Student Name : ");
					String studentName = sc.next().trim();
					sc.nextLine();
				
					if (!studentName.matches("[A-Za-z ]{3,}")) 
					{
					    throw new IllegalArgumentException("Name must contain only alphabets and minimum 3 characters.");
					}
					
					if (studentName == null || studentName.trim().isEmpty()) {
                        throw new IllegalArgumentException("Name cannot be blank.");
                    }
					
					System.out.println("Enter Age : ");
					int age = sc.nextInt();
					sc.nextLine();
					
					if(age<=0 && age >=50)
					{
						throw new IllegalArgumentException("Age must be positive...");
					}

					System.out.println("Enter Course : ");
					String course = sc.next();
					sc.nextLine();

					service.addStudent(new Student(id, studentName, age, course));
					break;

				case 2:
					service.viewAllStudents();
					break;

				case 3:
					System.out.println("Enter Student Id to Update : ");
					int updatedId = sc.nextInt();
					sc.nextLine();

					Student student = service.findById(updatedId);
					if (student != null) 
					{
						System.out.println("Enter New Student Name : ");
						student.setStudentName(sc.next());
						sc.nextLine();
						
						System.out.println("Enter New Age : ");
						int newAge = sc.nextInt();
						sc.nextLine();
						
						if(newAge <= 0)
						{
							throw new IllegalArgumentException("Age must be positive....");
						}
						student.setAge(newAge);
						
						System.out.println("Enter New Course : ");
						student.setCourse(sc.next());
						sc.nextLine();
						
						System.out.println("Student Updated Successfully......");
					}
					else
					{
						System.out.println("Student not found");
					}
					break;
					
				case 4 :
					System.out.println("Enter Student Id To Delete : ");
					int deletedId = sc.nextInt();
					service.deleteStudent(deletedId);
					break;
				
				case 5:
                    System.out.println("Exiting application...");
                    break;
                    
				default:
					System.out.println("Invalid Choice.....");
					break;
				}

			} catch (InputMismatchException e)
			{
				System.out.println("Invalid input! Please enter numbers only.");
				sc.nextLine();
			}
			catch (StudentNotFoundException e) 
			{
				System.out.println(e.getMessage());
			}
			catch (IllegalArgumentException e)
			{
				System.out.println("Error : " + e.getMessage());
			}
			catch (Exception e) 
			{
				System.out.println("Unexpected error occurred.");
			}
		} while (choice != 5);
		
		sc.close();
	}
}
