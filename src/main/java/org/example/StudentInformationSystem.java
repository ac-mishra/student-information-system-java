package org.example;

import java.util.Scanner;

public class StudentInformationSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentManager manager = new StudentManager();

        int choice=0;

        do {

            System.out.println("\n========= STUDENT INFORMATION SYSTEM =========");

            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");

            try {

                choice = sc.nextInt();
                sc.nextLine();

            } catch (Exception e) {

                System.out.println("❌ Invalid input! Enter numbers only.");
                sc.nextLine();
                continue;
            }

            switch (choice) {

                case 1:

                    System.out.print("Enter Student ID: ");
                    String id = sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();

                    if (!ValidationUtils.isValidAge(age)) {

                        System.out.println("❌ Invalid age!");
                        break;
                    }

                    System.out.print("Enter Grade: ");
                    double grade = sc.nextDouble();
                    sc.nextLine();

                    if (!ValidationUtils.isValidGrade(grade)) {

                        System.out.println("❌ Invalid grade!");
                        break;
                    }

                    System.out.print("Enter Contact: ");
                    String contact = sc.nextLine();

                    if (manager.studentExists(id)) {

                        System.out.println("❌ Student ID already exists!");
                        break;
                    }

                    Student student =
                            new Student(id, name, age, grade, contact);

                    manager.addStudent(student);

                    break;

                case 2:

                    manager.viewStudents();

                    break;

                case 3:

                    System.out.print("Enter Student ID or Name: ");

                    String keyword = sc.nextLine();

                    Student found = manager.searchStudent(keyword);

                    if (found != null) {

                        found.displayStudent();

                    } else {

                        System.out.println("❌ Student not found!");
                    }

                    break;

                case 4:

                    System.out.print("Enter Student ID to update: ");

                    String updateId = sc.nextLine();

                    System.out.print("Enter New Name: ");
                    String newName = sc.nextLine();

                    System.out.print("Enter New Age: ");
                    int newAge = sc.nextInt();

                    System.out.print("Enter New Grade: ");
                    double newGrade = sc.nextDouble();
                    sc.nextLine();

                    System.out.print("Enter New Contact: ");
                    String newContact = sc.nextLine();

                    boolean updated =
                            manager.updateStudent(updateId,
                                    newName,
                                    newAge,
                                    newGrade,
                                    newContact);

                    if (updated) {

                        System.out.println("✅ Student updated successfully!");

                    } else {

                        System.out.println("❌ Student not found!");
                    }

                    break;

                case 5:

                    System.out.print("Enter Student ID to delete: ");

                    String deleteId = sc.nextLine();

                    boolean deleted =
                            manager.deleteStudent(deleteId);

                    if (deleted) {

                        System.out.println("✅ Student deleted successfully!");

                    } else {

                        System.out.println("❌ Student not found!");
                    }

                    break;

                case 6:

                    System.out.println("Thank you for using the system!");

                    break;

                default:

                    System.out.println("❌ Invalid choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}
