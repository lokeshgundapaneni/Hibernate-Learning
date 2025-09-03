package com.telsuko.app;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.telsuko.model.Student1;

public class DataRetrival {

	@SuppressWarnings("removal")
	public static void main(String[] args) {
		Session session=null;
		SessionFactory sessionFactory = new Configuration().configure().addAnnotatedClass(Student1.class).buildSessionFactory();
		try
		{
			session = sessionFactory.openSession();
			Student1 student1 =session.get(Student1.class, 1);
		    System.out.println(student1);
		   	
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
