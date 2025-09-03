package com.telsuko.app;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.telsuko.model.Employee;

public class LaunchSelective {

	public static void main(String[] args) {
		Session session=null;
		Transaction transaction=null;
		boolean flag=false;
		SessionFactory sessionFactory = new Configuration().configure().addAnnotatedClass(Employee.class).buildSessionFactory();
		try
		{
			session = sessionFactory.openSession();
			transaction=session.beginTransaction();
			
			Employee e=new Employee();
			e.setEid(1);
			e.seteName("Shruthi");
			e.seteCity("warangal");
			e.setEage(21);
			
			session.persist(e);
			flag=true;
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
