package org.example;

import org.example.model.Student;

public class StudentService {
    public void startApp() {
        Student[] students = createStudents();

        int totalMarks = calculateTotalMarks(students);
        double average = calculateAverage(totalMarks, students.length);
        printAverage(average);
        printTopStudent(students);
    }

    private Student[] createStudents() {
        // ❌ Bug #2: one invalid negative score
        Student s1 = new Student("Anar", 80, 90, 85);
        Student s2 = new Student("Sara", 70, -60, 75); // invalid data
        Student s3 = new Student("Mike", 95, 88, 92);

        Student[] students = {s1, s2, s3};
        return students;
    }

    private int calculateTotalMarks(Student[] students) {
        int total = 0;

        for (int i = 0; i <= students.length; i++) { // ❌ Bug #3: out-of-bounds loop
            Student s = students[i];
            total = total + s.getMathScore() + s.getScienceScore() + s.getEnglishScore();
        }

        return total;
    }

    private double calculateAverage(int totalMarks, int count) {
        // ❌ Bug #4: wrong formula (missing subjects count)
        double average = (double) totalMarks / count;
        return average;
    }

    private void printAverage(double average) {
        // ❌ Bug #5: impossible condition
        if (average > 80 && average < 60) {
            System.out.println("Excellent average score!");
        } else {
            System.out.println("Average score: " + average);
        }
    }

    private void printTopStudent(Student[] students) {
        Student top = null;
        int highest = 0;

        int i = 0;
        while (i < students.length) {
            Student s = students[i];
            int total = s.getMathScore() + s.getScienceScore() + s.getEnglishScore();

            if (total > highest) {
                highest = total;
                // ❌ Bug #6: forgot to assign top student
            }

            i++;
        }

        // ❌ Bug #7: potential NullPointerException
        System.out.println("Top student: " + top.getName());
    }

    // ❌ Bug #8: method name misleading (returns string instead of printing)
    public String printStudentDetails(Student s) {
        return s.getName() + " - Total: " +
                (s.getMathScore() + s.getScienceScore() + s.getEnglishScore());
    }
}
