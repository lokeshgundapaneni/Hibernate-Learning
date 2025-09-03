package com.telsuko.app;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.telsuko.model.Student;

public class LaunchStandardApp {

	public static void main(String[] args) {
		Configuration config=null;
		SessionFactory sessionFactory=null;
		Session session=null;
		Transaction transaction=null;
		boolean flag=false;
		
		config=new Configuration();
		config.configure();
		sessionFactory=config.buildSessionFactory();
		session=sessionFactory.openSession();
		
		Student student=new Student();
		student.setSid(2);
		student.setSname("HARSHITH REDDY");
		student.setScity("RATHAN KUMAR");
		
		Student student1=session.get(Student.class, 2);
		if(student1!=null)
		{
			student1.setScity("KAMAREDDY PALLI");
		}
		try
		{
			transaction=session.beginTransaction();
			session.persist(student1);
			flag=true;
			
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
			if(flag==true)
			{
				transaction.commit();
			}
			else
			{
				transaction.rollback();
			}
			
			session.close();
			sessionFactory.close();
		}
		

	}

}
