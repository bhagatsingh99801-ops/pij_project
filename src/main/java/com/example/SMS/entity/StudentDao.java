package com.example.SMS.entity;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class StudentDao {

    private SessionFactory factory;

    public StudentDao() {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        cfg.addAnnotatedClass(Student_SMS.class);
        cfg.addAnnotatedClass(Course_SMS.class);
        factory =cfg.buildSessionFactory();
    }

    public void addStudent(Student_SMS s) {
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();
        session.save(s);
        tx.commit();
        session.close();
    }

    public List<Student_SMS> getAllStudents() {
        Session session = factory.openSession();
        List<Student_SMS> list = session.createQuery("from Student_SMS", Student_SMS.class).list();
        session.close();
        return list;
    }

    public Student_SMS getStudent(int id) {
        Session session = factory.openSession();
        Student_SMS s = session.get(Student_SMS.class, id);
        session.close();
        return s;
    }

    public void updateStudent(Student_SMS s) {
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();
        session.update(s);
        tx.commit();
        session.close();
    }

    public void deleteStudent(int id) {
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();
        Student_SMS s = session.get(Student_SMS.class, id);
        if (s != null) {
            session.delete(s);
        }
        tx.commit();
        session.close();
    }
}
