package com.telsuko.app;
import java.util.HashSet;
import java.util.Set;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.telsuko.model.Courses;
import com.telsuko.model.Student;

public class LaunchMany2Many {
    public static void main(String[] args) {
        Configuration config = new Configuration().configure();
        SessionFactory sessionFactory = config.buildSessionFactory();
        Session session = sessionFactory.openSession();
        Transaction transaction = null;
        boolean flag = false;

        Courses c1 = new Courses();
        c1.setCourseName("Java");
        c1.setCouseCost(2000);

        Courses c2 = new Courses();
        c2.setCourseName("Hibernate");
        c2.setCouseCost(4000);

        Courses c3 = new Courses();
        c3.setCourseName("Spring");
        c3.setCouseCost(5000);

        Set<Courses> set1 = new HashSet<>();
        set1.add(c1);
        set1.add(c2);
        set1.add(c3);

        Set<Courses> set2 = new HashSet<>();
        set2.add(c1);
        set2.add(c2);

        Student s1 = new Student();
        s1.setSname("Lokesh");
        s1.setScity("Nandana Marella");
        s1.setCousrselist(set1);

        Student s2 = new Student();
        s2.setSname("Vijetha");
        s2.setScity("Warangal");
        s2.setCousrselist(set2);

        Student s3 = new Student();
        s3.setSname("Harshith");
        s3.setScity("Parkal Bidda");
        s3.setCousrselist(set1);

        try {
            transaction = session.beginTransaction();
            session.persist(s1);
            session.persist(s2);
            session.persist(s3);
            flag = true;
        } catch (HibernateException e) {
            e.printStackTrace();
        } finally {
            if (flag) {
                transaction.commit();
            } else {
                transaction.rollback();
            }
            session.close();
        }
    }
}

