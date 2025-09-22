package org.example;

import java.io.FileWriter;
import java.io.Writer;
public class Main {
    public static void main(String[] args) {

        String folderPath = System.getProperty("user.home") + "/Desktop/Java Curriculum";

        Student[] students = new Student[5];

        students [0] = new Student(1, "Henry", "Tran", "10/19/2002",
                "Male", 22);
        students[1] = new Student(2, "Megan", "Fox", "12/5/1986",
                "Female", 39);
        students[2] = new Student(3, "Patrick", "Mahomes", "6/4/1995",
                "Male", 30);
        students[3] = new Student(4, "Lebron", "James", "2/16/1984",
                "Male", 40);
        students[4] = new Student(5, "Cristiano", "Ronaldo", "5/3/1985",
                "Male", 40);

        try {
            Writer wr = new FileWriter(folderPath + "/student.csv");

            for (int i = 0; i < students.length; i++) {
                Student student = students[i];
                wr.write(student.getAdmissionNum() + "," + student.getFirstName() + "," +
                        student.getLastName() + "," + student.getDofBirth() + "," +
                            student.getGender() + "," + student.getAge() + "\n");
            }
            wr.close();
        } catch (java.lang.Exception e) {
            throw new RuntimeException(e);
        }
        System.out.println("student data has been written into the CSV file successfully");
    }
}