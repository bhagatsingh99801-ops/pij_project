package com.example.SMS.entity;

import java.util.List;

import jakarta.persistence.*; 
 
@Entity 
public class Student_SMS { 
 
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    private int id; 
 
    private String name; 
    private String email; 
  
    @ManyToOne 
    @JoinColumn(name = "course_id") // FK column in student_sms table 
    private Course_SMS course; 
    
    // Getters and Setters 
    public int getId() { return id; } 
    public void setId(int id) { this.id = id; } 
 
    public String getName() { return name; } 
    public void setName(String name) { this.name = name; } 
 
    public String getEmail() { return email; } 
    public void setEmail(String email) { this.email = email; } 
public Course_SMS getCourse() { return course; } 
public void setCourse(Course_SMS course) { this.course = course; } 
@Override 
public String toString() { 
return "Student_SMS [id=" + id + ", name=" + name + ", email=" + 
email 
+ ", course=" + (course != null ? course.getCourseName() : 
null) + "]"; 
} 
}