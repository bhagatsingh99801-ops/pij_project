package com.example.SMS.entity;

import jakarta.persistence.*; 
import java.util.List; 
 
@Entity 
public class Course_SMS { 
 
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    private int id; 
 
    private String courseName; 
 
    @OneToMany(mappedBy = "course") // Back-reference to Student_SMS 
    private List<Student_SMS> students; 
 
    // Getters & Setters 
    public int getId() { return id; } 
    public void setId(int id) { this.id = id; } 
 
    public String getCourseName() { return courseName; } 
    public void setCourseName(String courseName) { this.courseName = 
courseName; } 
 
    public List<Student_SMS> getStudents() { return students; } 
    public void setStudents(List<Student_SMS> students) { this.students = 
students; } 
 
    @Override 
    public String toString() { 
        return "Course_SMS [id=" + id + ", courseName=" + courseName + "]"; 
    } 
} 