package com.internship.calculator;

import java.util.ArrayList;
import java.util.Scanner;

public class StudentRecordSystem {
	public static void main(String[] args) {
		ArrayList<Student> students = new ArrayList<>();
		Scanner sc = new Scanner(System.in);
		int choice;
		
		do {
			System.out.println("\n=== Student Record management System ===");
			System.out.println("1. Add Student");
			System.out.println("2. View Student");
			System.out.println("3. Update Student");
			System.out.println("4. Delete Student");
			System.out.println("5. Exit");
			System.out.println("Enter your choice: ");
			choice = sc.nextInt();
			
			switch(choice) {
			case 1 :
				//Add Student
				System.out.println("Enter ID: " );
				int id = sc.nextInt();
				sc.nextLine();
				System.out.println("Enter Name: ");
				String name = sc.nextLine();
				System.out.println("Enter Marks: ");
				double marks = sc.nextDouble();
				students.add(new Student(id, name, marks));
				System.out.println("Student added successfully!");
				break; 
				
			case 2:
				//View all Students
				if(students.isEmpty()) {
					System.out.println("No records found!");
				}else {
					System.out.println("Student Records");
					for (Student s : students) {
						System.out.println("ID: " + s.id + " | Name: " + s.name+ " | Marks: " + s.marks);
						
					}
				}
				break;
			case 3: 
				//Update Student
				System.out.println("Enter ID to update: ");
				int updateID = sc.nextInt();
				boolean found = false;
				for (Student s : students) {
					if(s.id == updateID) {
						sc.nextLine();
						System.out.println("Enter new Name: ");
						s.name = sc.nextLine();
						System.out.println("Enter new marks: ");
						s.marks = sc.nextDouble();
						System.out.println("Record update successfully!");
						found = true;
						break;
					}
					
				}
				if(!found) {
					System.out.println("Student not found");
					break;
					
				}
			case 4:
				System.out.println("Enter ID to delete: ");
				int deleteID = sc.nextInt();
				Student toRemove = null;
				for (Student s : students) {
					if(s.id == deleteID) {
						toRemove = s;
						break;
					}
					
				}
				if(toRemove != null) {
					students.remove(toRemove);
						System.out.println("Student delete successfully!");
					}else {
						System.out.println("Student not found!");
				}
				break;
				
			case 5:
				System.out.println("Exiting.... Thank you!");
				break;
				default:
					System.out.println("Invalid choice! Try again.");
			}
		}while(choice != 5);
		sc.close();
	}

}
