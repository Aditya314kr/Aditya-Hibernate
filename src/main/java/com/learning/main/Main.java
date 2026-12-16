package com.learning.main;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.boot.Metadata;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;

import com.learning.configuration.HibernateConfiguration;
import com.learning.entity.Employee;


public class Main {
	public static void main(String[] args) {
 Employee e= new Employee("Adi","male",60000);
 

	SessionFactory sessionFactory = HibernateConfiguration.getSessionFactory();

	Session session = sessionFactory.openSession();
	
	Transaction transaction = session.beginTransaction();

	session.persist(e);

	transaction.commit();
	
	sessionFactory.close();
	
 
 // session factory ko close kar diya karne ke badh end ma voh destroy kar deta ha table 
 sessionFactory.close();
}
}