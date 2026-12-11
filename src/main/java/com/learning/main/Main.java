package com.learning.main;

import com.learning.entity.Employee;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
public class Main {
	public static void main(String[] args) {
 Employee e= new Employee(1,"Ansh","male",60000);
 Configuration cfg=new Configuration().configure("hibernate.cfg.xml");
 SessionFactory sessionFactory = cfg.buildSessionFactory();

 Session session = sessionFactory.openSession();
Transaction transaction=session.beginTransaction();
 session.persist(e);
 transaction.commit();
 
}
}