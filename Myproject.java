package com.student.performance;

import java.util.*;

public class Myproject {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<StudentInfo> students = new ArrayList<>(); // List to store 10 students

        // Capture 10 Students Information
        for (int i = 0; i < 10; i++) {
            try {
                System.out.println("Enter details for Student " + (i + 1));
                // Input for student ID
                System.out.print("Student ID: ");
                int id = scanner.nextInt();
                // Input for student name
                System.out.print("Student Name: ");
                scanner.nextLine(); // Consume newline
                String name = scanner.nextLine();
                // Input for CGPA with validation
                System.out.print("CGPA: ");
                double cgpa = scanner.nextDouble();
                if (cgpa < 0 || cgpa > 10) {
                    throw new StudentsMarksException("Invalid CGPA value. Must be between 0 and 10.");
                }
                // Input for subject marks
                Map<String, Integer> subjects = new HashMap<>();
                System.out.print("Maths Marks: ");
                subjects.put("Maths", scanner.nextInt());
                System.out.print("Physics Marks: ");
                subjects.put("Physics", scanner.nextInt());
                System.out.print("Chemistry Marks: ");
                subjects.put("Chemistry", scanner.nextInt());
                // Add the student to the list
                students.add(new StudentInfo(id, name, cgpa, subjects));
            } catch (StudentsMarksException e) {
                System.out.println(e.getMessage());
                i--; // Retry the current student
            }
        }

        // Create PerformanceEvaluation instance
        PerformanceEvaluation performanceEvaluation = new PerformanceEvaluationImpl(students);

        while (true) {
            // Menu options
            System.out.println("\nMenu:");
            System.out.println("1. Compare Two Students");
            System.out.println("2. Profile Information of All Students");
            System.out.println("3. Average CGPA of All Students");
            System.out.println("4. Compare Two Student Objects (HashCode & Equals)");
            System.out.println("5. Quit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            switch (choice) {
                case 1:
                    // Compare two students
                    System.out.print("Enter Student 1 ID: ");
                    int id1 = scanner.nextInt();
                    System.out.print("Enter Student 2 ID: ");
                    int id2 = scanner.nextInt();
                    StudentInfo student1 = students.stream().filter(s -> s.getStudentId() == id1).findFirst().orElse(null);
                    StudentInfo student2 = students.stream().filter(s -> s.getStudentId() == id2).findFirst().orElse(null);
                    if (student1 != null && student2 != null) {
                        performanceEvaluation.compareStudents(student1, student2);
                    } else {
                        System.out.println("One or both students not found.");
                    }
                    break;
                case 2:
                    // Display all students
                    performanceEvaluation.displayAllStudents();
                    break;
                case 3:
                    // Calculate and display average CGPA
                    double averageCgpa = performanceEvaluation.calculateAverageCGPA();
                    System.out.println("Average CGPA: " + averageCgpa);
                    break;
                case 4:
                    // Compare two students using hashCode and equals
                    System.out.print("Enter Student 1 ID: ");
                    int hashId1 = scanner.nextInt();
                    System.out.print("Enter Student 2 ID: ");
                    int hashId2 = scanner.nextInt();
                    StudentInfo hashStudent1 = students.stream().filter(s -> s.getStudentId() == hashId1).findFirst().orElse(null);
                    StudentInfo hashStudent2 = students.stream().filter(s -> s.getStudentId() == hashId2).findFirst().orElse(null);
                    if (hashStudent1 != null && hashStudent2 != null) {
                        System.out.println("HashCode Student 1: " + hashStudent1.hashCode());
                        System.out.println("HashCode Student 2: " + hashStudent2.hashCode());
                        System.out.println("Are they equal? " + hashStudent1.equals(hashStudent2));
                    } else {
                        System.out.println("One or both students not found.");
                    }
                    break;
                case 5:
                    // Exit the program
                    System.out.println("Exiting...");
                    scanner.close();
                    return;
                default:
                    // Handle invalid choice
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}
