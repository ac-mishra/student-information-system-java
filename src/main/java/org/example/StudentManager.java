package org.example;

import java.util.ArrayList;

public class StudentManager {

    private ArrayList<Student> students = new ArrayList<>();

    // Add Student
    public void addStudent(Student student) {
        students.add(student);

        System.out.println("✅ Student added successfully!");

    }

    // View Students
    public void viewStudents() {

        if (students.isEmpty()) {

            System.out.println("No students found.");
            return;
        }

        System.out.println("\n========== STUDENT LIST ==========");

        System.out.printf("%-10s %-20s %-5s %-10s %-20s\n",
                "ID", "NAME", "AGE", "GRADE", "CONTACT");

        System.out.println("--------------------------------------------------------------");

        for (Student s : students) {

            System.out.printf("%-10s %-20s %-5d %-10.2f %-20s\n",
                    s.getStudentId(),
                    s.getName(),
                    s.getAge(),
                    s.getGrade(),
                    s.getContact());
        }
    }

    // Search Student
    public Student searchStudent(String keyword) {

        keyword = keyword.trim().toLowerCase();

        for (Student s : students) {

            String studentId =
                    s.getStudentId().trim().toLowerCase();

            String studentName =
                    s.getName().trim().toLowerCase();

            if (studentId.equals(keyword)
                    || studentName.contains(keyword)) {

                return s;
            }
        }

        return null;
    }

    // Delete Student
    public boolean deleteStudent(String id) {

        Student student = searchStudent(id);

        if (student != null) {

            students.remove(student);

            return true;
        }

        return false;
    }

    // Update Student
    public boolean updateStudent(String id,
                                 String name,
                                 int age,
                                 double grade,
                                 String contact) {

        Student student = searchStudent(id);

        if (student != null) {

            student.setName(name);
            student.setAge(age);
            student.setGrade(grade);
            student.setContact(contact);

            return true;
        }

        return false;
    }

    public boolean studentExists(String id) {

        for (Student s : students) {

            if (s.getStudentId().equalsIgnoreCase(id)) {
                return true;
            }
        }

        return false;
    }
}
