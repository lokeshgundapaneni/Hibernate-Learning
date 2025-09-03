package com.telsuko.app;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.telsuko.model.Student;

public class LaunchConfigure {

    public static void main(String[] args) {
    	 Configuration config = new Configuration();
        SessionFactory sessionFactory = null;
        Session session = null;
        Transaction transaction = null;
        boolean flag = false;

        try {
//            config.setProperty("hibernate.connection.driver_class","com.mysql.jdbc.Driver");
//            config.setProperty("hibernate.connection.url","jdbc:mysql://localhost:3306/hibernate");
//            config.setProperty("hibernate.connection.username","root");
//            config.setProperty("hibernate.connection.password","MySql@8");
//            config.setProperty("hibernate.dialect","org.hibernate.dialect.MySQLDialect");
//            config.setProperty("hibernate.show_sql","true");
//            config.setProperty("hibernate.format_sql","true");
            
            config.addAnnotatedClass(Student.class);
            SessionFactory sessionFactory1=config.buildSessionFactory();
            session = sessionFactory1.openSession();
            transaction = session.beginTransaction();

            Student s=new Student();
//            s.setSid(38);
            s.setSname("a");
            s.setScity("hyderabad");
            
            session.persist(s);
            flag = true;
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (transaction != null) {
                if (flag) {
                    transaction.commit();
                } else {
                    transaction.rollback();
                }
            }
            if (session != null) {
                session.close();
            }
            if (sessionFactory != null) {
                sessionFactory.close();
            }
        }
    }
}
