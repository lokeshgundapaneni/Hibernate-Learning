package com.telsuko.app;

import java.util.ArrayList;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.telsuko.model.AnswerTable;
import com.telsuko.model.QuestionTable;
public class LaunchApp {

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
		
		QuestionTable q1=new QuestionTable();
		q1.setId(1);
		q1.setQuestion("what is hibernate?");
		
		AnswerTable Answer1=new AnswerTable();
		Answer1.setId(1);
		Answer1.setAnswer("hibernate is a Frmework");
		Answer1.setQuestionlist(q1);
		
		AnswerTable Answer2=new AnswerTable();
		Answer2.setId(2);
		Answer2.setAnswer("hibernate is a implementation of JPA");
		Answer2.setQuestionlist(q1);
		
		ArrayList<AnswerTable> list=new ArrayList<>();
		list.add(Answer1);
		list.add(Answer2);
		
		q1.setAnswerlist(list);
		
		try
		{
			transaction=session.beginTransaction();
			session.persist(q1);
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
			}
			else
			{
				transaction.rollback();
			}
			sessionFactory.close();
			session.close();
		}
	}

}