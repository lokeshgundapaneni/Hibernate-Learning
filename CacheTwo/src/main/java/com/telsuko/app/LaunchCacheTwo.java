package com.telsuko.app;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.telsuko.model.Student;

public class LaunchCacheTwo {

	public static void main(String[] args) {
		SessionFactory SessionFactory = new Configuration().configure()
										.addAnnotatedClass(Student.class).buildSessionFactory();
		Session session1=null;
		Session session2=null;
		
		try
		{
			session1=SessionFactory.openSession();
			session2=SessionFactory.openSession();
			Student s1=session1.get(Student.class, 1);
			System.out.println(s1);
			Student s2=session1.get(Student.class, 1);
			System.out.println(s2);
			Student s3=session2.get(Student.class, 1);
			System.out.println(s3);
		}
		catch(HibernateException e)
		{
			e.printStackTrace();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}

	}

}
