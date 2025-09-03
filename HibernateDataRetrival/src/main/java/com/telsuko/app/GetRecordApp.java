package com.telsuko.app;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.telsuko.model.Student1;

public class GetRecordApp {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		Session session1=null;
		Session session2=null;
		SessionFactory sessionFactory = new Configuration()
				.configure()
				.addAnnotatedClass(Student1.class)
				.buildSessionFactory();
		try
		{
			session1 = sessionFactory.openSession();
			session2 = sessionFactory.openSession();
//			student1 student1 =session.get(student1.class, 1);
			Student1 student1 = session1.get(Student1.class,1);
			System.out.println(student1);
			Student1 student2 = session1.get(Student1.class,2);
			System.out.println(student2);
			Student1 student3 = session1.get(Student1.class,1);
			System.out.println(student3);
			Student1 student4 = session1.get(Student1.class,2);
			System.out.println(student4);
			
			
			Student1 student5 = session2.get(Student1.class,2);
			System.out.println(student5);
			
		   	
		}
		catch(HibernateException e)
		{
			e.printStackTrace();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
		finally
		{
			session1.close();
			session2.close();
		}
	}

}
