package com.benediktas.demojavafxproject.models;

public class Student {

    private String name;
    private String email;
    private String group;
    private String description;

    public Student(String name, String email, String group, String description) {
        this.name = name;
        this.email = email;
        this.group = group;
        this.description = description;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getGroup() {
        return group;
    }

    public String getDescription() {
        return description;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setGroup(String group) {
        this.group = group;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", group='" + group + '\'' +
                ", description='" + description + '\'' +
                '}';
    }
}