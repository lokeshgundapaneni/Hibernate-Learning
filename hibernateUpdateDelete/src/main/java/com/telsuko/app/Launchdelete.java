package com.telsuko.app;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.telsuko.model.student;

public class Launchdelete {

	public static void main(String[] args) {
		Session session=null;
		Transaction transaction=null;
		boolean flag=false;
		SessionFactory sessionFactory = new Configuration().configure().addAnnotatedClass(student.class).buildSessionFactory();
		try
		{
			session = sessionFactory.openSession();
			transaction=session.beginTransaction();
			
			student student =new student();
			student.setSid(3);
			student.setScity("Nekkonda");
			student.setSname("Rathankumar");
			
			//session.delete(Object)
			session.remove(student);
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
