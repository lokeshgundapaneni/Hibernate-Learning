package com.telsuko.app;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.telsuko.model.Student;

public class Launch {

	public static void main(String[] args) {
		
		//Step1:Configuration object
		Configuration config=new Configuration();
		
		//Step2: configure hibernate.cfg.xml into the Configuration object
		config.configure();
		
		//Step3: create a sessionFactory
		SessionFactory SessionFactory=config.buildSessionFactory();
		
		//step4: Get the Session object from the SessionFactory
		Session session =SessionFactory.openSession();
		
		//step5:Begin the transaction within the file
		Transaction transaction=session.beginTransaction();
				
		Student student =new Student();
		student.setSid(1);
		student.setSname("Lokesh");
		student.setScity("nandanamarella");
		
		//Step6: perform operation
		session.persist(student);
		
		//Step7:performing Transaction operation
		transaction.commit();
		
		//Step8:close the session
		session.close();

	}

}
