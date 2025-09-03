package com.telsuko.app;

import java.util.List;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.MutationQuery;
import org.hibernate.query.Query;

import com.telsuko.model.student;

public class LaunchUpdateDelete {

	public static void main(String[] args) {
		SessionFactory sessionFactory = new Configuration().configure().addAnnotatedClass(student.class).buildSessionFactory();
		Session session=null;
		Transaction transaction=null;
		boolean Flag=false;
		int count=0;
		try
		{
			session = sessionFactory.openSession();
			transaction =session.beginTransaction();
//			count = session.createMutationQuery("update student set scity=:city WHERE Sname=:name")
//					.setParameter("city", "Ongole").setParameter("name","Bhargavi").executeUpdate();
			count=session.createMutationQuery("DELETE FROM student WHERE Sname=:name")
					.setParameter("name", "srinath").executeUpdate();
			Flag=true;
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
			if(Flag==true)
			{
				transaction.commit();
				System.out.println("no of rows Updated :"+count);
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