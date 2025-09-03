package com.telsuko.app;

import java.util.List;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import com.telsuko.model.student;

public class LaunchHql {

	public static void main(String[] args) {
		Session session=null;
//		Transaction transaction=null;
//		boolean Flag=false;
		SessionFactory sessionFactory = new Configuration().configure().addAnnotatedClass(student.class).buildSessionFactory();
		
//		student s=new student();
//		s.setSid(2);
//		s.setSname("srinath");
//		s.setScity("Khammam");
		try
		{
			session = sessionFactory.openSession();
//			transaction =session.beginTransaction();
//			session.persist(s);
//			Flag=true;
//			
			
//			select * from studenttable
//			Query<student> query=session.createQuery("from student WHERE scity=:city",student.class);
			Query<String> query=session.createQuery("SELECT Sname from student WHERE scity IN(:city1,:city2)",String.class);
			query.setParameter("city1", "khammam");
			query.setParameter("city2", "kodad");
			List<String> listStudent=query.list();
			listStudent.forEach((s)->System.out.println(s));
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
//			if(Flag==true)
//			{
//				transaction.commit();
//			}
//			else
//			{
//				transaction.rollback();
//			}
			session.close();
			sessionFactory.close();
		}

	}

}
