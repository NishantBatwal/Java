
package com.academy;

public class Student {

    private int studId;
    private String fullname;
    private String email;
    private int age;
    private String course;

    // Default constructor
    public Student() {
    }

    // Parameterized constructor
    public Student(int studId, String fullname,
                   String email, int age, String course) {

        this.studId = studId;
        this.fullname = fullname;
        this.email = email;
        this.age = age;
        this.course = course;
    }

    // Getters and Setters

    public int getStudId() {
        return studId;
    }

    public void setStudId(int studId) {
        this.studId = studId;
    }

    public String getFullname() {
        return fullname;
    }

    public void setFullname(String fullname) {
        this.fullname = fullname;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }
}
