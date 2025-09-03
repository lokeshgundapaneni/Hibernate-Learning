package com.telsuko.app;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.telsuko.model.student;

public class LaunchLob {

    public static void main(String[] args) {
        Configuration config = null;
        SessionFactory sessionFactory = null;
        Session session = null;
        Transaction transaction = null;
        boolean flag = false;

        FileInputStream fs = null;
        byte image[] = null;
        FileReader reader = null;
        char textfile[] = null;

        try {
            config = new Configuration().configure("hibernate.cfg.xml");
            config.addAnnotatedClass(student.class);
            sessionFactory = config.buildSessionFactory();
            session = sessionFactory.openSession();

            fs = new FileInputStream("C:\\Users\\lokes\\OneDrive\\Pictures\\lokesh.jpg");
            image = new byte[fs.available()];
            fs.read(image);

            File file = new File("C:\\Users\\lokes\\OneDrive\\Documents\\SampleText.txt");
            reader = new FileReader(file);
            textfile = new char[(int) file.length()];
            reader.read(textfile);

            student s = new student();
            s.setSid(1);
            s.setSname("Bhargavi");
            s.setScity("Kodad");
            s.setImage(image);
            s.setText(textfile);

            transaction = session.beginTransaction();
            session.persist(s);
            flag = true;

        } catch (HibernateException | IOException e) {
            e.printStackTrace();
        } finally {
            if (flag) {
                transaction.commit();
                System.out.println("Data inserted successfully!");
            } else {
                if (transaction != null) transaction.rollback();
            }
            if (session != null) session.close();
            if (sessionFactory != null) sessionFactory.close();
            try {
                if (fs != null) fs.close();
                if (reader != null) reader.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
