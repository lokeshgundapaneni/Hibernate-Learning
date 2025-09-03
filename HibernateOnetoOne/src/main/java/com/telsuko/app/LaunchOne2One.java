package com.telsuko.app;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.telsuko.model.Answer;
import com.telsuko.model.Question;
public class LaunchOne2One {

	public static void main(String[] args) {
		Configuration config=null;
		SessionFactory sessionFactory=null;
		Session session=null;
		Transaction transaction=null;
		boolean Flag=false;
		
		config=new Configuration();
		config.configure();
		sessionFactory=config.buildSessionFactory();
		session=sessionFactory.openSession();
		
		Question q1=new Question();
		q1.setId(1);
		q1.setQuestion("what is JPA");
		
		Answer a1=new Answer();
		a1.setId(1);
		a1.setAnswer("JPA is a Java specification that standardizes ORM to manage relational data using Java objects");
		
		q1.setAnswer(a1);
		a1.setQuestion(q1);
		
		
		Question q2=new Question();
		q2.setId(2);
		q2.setQuestion("what is Hibernate");
		
		Answer a2=new Answer();
		a2.setId(2);
		a2.setAnswer("Hibernate is ORM framework");
		

		q2.setAnswer(a2);
		a2.setQuestion(q2);
		
		Question q=session.get(Question.class, 2);
		System.out.println(q);
		
//		try
//		{
////			transaction=session.beginTransaction();
////			session.persist(q1);
////			session.persist(a1);
////			
////			session.persist(q2);
////			session.persist(a2);
////			Flag=true;
//		}
//		catch(HibernateException e)
//		{
//			e.printStackTrace();
//		}
//		catch(Exception e)
//		{
//			e.printStackTrace();
//		}
//		finally
//		{
//			if(Flag==true)
//			{
//				transaction.commit();
//			}
//			else
//			{
//				transaction.rollback();
//			}
//			sessionFactory.close();
//			session.close();
//		}
	}

}
