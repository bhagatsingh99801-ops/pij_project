package com.example.SMS.entity;


import java.util.List; 
import org.hibernate.Session; 
import org.hibernate.SessionFactory; 
import org.hibernate.Transaction; 
import org.hibernate.cfg.Configuration; 

public class CourseDao 
{ 
private SessionFactory factory; 
public CourseDao() 
{ 
// Include Course_SMS as an annotated class 
	 Configuration cfg = new Configuration();
     cfg.configure("hibernate.cfg.xml");
     cfg.addAnnotatedClass(Course_SMS.class);
     cfg.addAnnotatedClass(Student_SMS.class);
     factory =cfg.buildSessionFactory();
} 

public void addCourse(Course_SMS course) { 
Session session = factory.openSession(); 
Transaction tx = session.beginTransaction(); 
session.save(course); 
tx.commit(); 
session.close(); 
} 

public List<Course_SMS> getAllCourses() { 
Session session = factory.openSession(); 
List<Course_SMS> list = session.createQuery("from Course_SMS", 
Course_SMS.class).list(); 
session.close(); 
return list; 
} 

public Course_SMS getCourse(int id) { 
Session session = factory.openSession(); 
Course_SMS course = session.get(Course_SMS.class, id); 
session.close(); 
return course; 
} 

public void updateCourse(Course_SMS course) { 
Session session = factory.openSession(); 
Transaction tx = session.beginTransaction(); 
session.update(course); 
tx.commit(); 
session.close(); 
} 
public void deleteCourse(int id) { 
Session session = factory.openSession(); 
Transaction tx = session.beginTransaction(); 
Course_SMS course = session.get(Course_SMS.class, id); 
if (course != null) { 
session.delete(course); 
} 

tx.commit(); 
session.close(); 
} 
}