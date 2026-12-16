package com.learning.main;

import com.learning.configuration.HibernateConfiguration;
import com.learning.entity.Employee;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
public class Main {
	public static void main(String[] args) {
 Employee e= new Employee("Amit","male",4000);
// Configuration cfg=new Configuration().configure("hibernate.cfg.xml"); // hibernate configuration ma   method banaya therefore iski need nahi
// SessionFactory sessionFactory = cfg.buildSessionFactory();

 
 
 // method call ke badh yeh use karege
 SessionFactory sessionFactory = HibernateConfiguration.getSessionFactory();
 Session session = sessionFactory.openSession();
Transaction transaction=session.beginTransaction();
 session.persist(e);
 transaction.commit();
 
}
}