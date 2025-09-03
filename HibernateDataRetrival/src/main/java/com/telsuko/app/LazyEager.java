package com.telsuko.app;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.telsuko.model.Student1;


public class LazyEager {
	public static void main(String args[])
	{
		Session session=null;
		SessionFactory sessionFactory = new Configuration()
				.configure()
				.addAnnotatedClass(Student1.class)
				.buildSessionFactory();
		try
		{
			session = sessionFactory.openSession();
//			student1 student1 =session.get(student1.class, 1);
			Student1 student = session.getReference(Student1.class,1);


		    System.out.println("SID :" +student.getSid());
		    System.out.println("Sname :" +student.getSname());
		    System.out.println("Scity :" +student.getScity());
		   	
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
