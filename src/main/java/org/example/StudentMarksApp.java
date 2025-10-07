package org.example;

public class StudentMarksApp {
    public static void main(String[] args) {
        System.out.println("=== Starting Student Marks Application ===");

        StudentService service = new StudentService();
        service.startApp();
    }
}
