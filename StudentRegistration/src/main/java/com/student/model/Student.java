package com.student.model;
public class Student {
    private int id;
    private String name;
    private String email;
    private String course;
    private String gender;
    private String mobile;

    public Student() {
    }
    public Student(int id, String name, String email,
                   String course, String gender, String mobile) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.course = course;
        this.gender = gender;
        this.mobile = mobile;
    }

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }
    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }
    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }
}
