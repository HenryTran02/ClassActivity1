package org.example;

public class Student {

    private int admissionNum;

    private String firstName;

    private String lastName;

    private String dOfBirth;

    private String gender;

    private int age;

    public Student(int admissionNum, java.lang.String firstName, java.lang.String lastName,
                   java.lang.String dOfBirth, java.lang.String gender, int age) {
        this.admissionNum = admissionNum;
        this.firstName = firstName;
        this.lastName = lastName;
        this.dOfBirth = dOfBirth;
        this.gender = gender;
        this.age = age;
    }

    public int getAdmissionNum() {
        return admissionNum;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getDofBirth() {
        return dOfBirth;
    }

    public String getGender() {
        return gender;
    }

    public int getAge() {
        return age;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "Student{" +
                "admissionNum=" + admissionNum +
                ", firstName=" + firstName +
                ", lastName=" + lastName +
                ", DOfBirth=" + dOfBirth +
                ", gender=" + gender +
                ", age=" + age +
                '}';
    }
}
