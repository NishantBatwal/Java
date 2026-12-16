package com.academy;

public class Student {

    private int studId;
    private String fullname;
    private String email;
    private int age;
    private String course;

    public Student(int studId, String fullname,
                   String email, int age, String course) {

        this.studId = studId;
        this.fullname = fullname;
        this.email = email;
        this.age = age;
        this.course = course;
    }

    public int getStudId() {
        return studId;
    }

    public String getFullname() {
        return fullname;
    }

    public String getEmail() {
        return email;
    }

    public int getAge() {
        return age;
    }

    public String getCourse() {
        return course;
    }
}