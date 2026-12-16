package com.learning.configuration;
import org.hibernate.SessionFactory;
import org.hibernate.boot.Metadata;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;

public class HibernateConfiguration {
	

		public static SessionFactory getSessionFactory() {
/*
		StandardServiceRegistry ssr = new StandardServiceRegistryBuilder().configure("hibernate.cfg.xml").build();

		Metadata metadata = new MetadataSources(ssr).getMetadataBuilder().build();
	
		SessionFactory factory = metadata.buildSessionFactory();

		return factory;

		*/	
			
			// short way to return
		return new MetadataSources(new StandardServiceRegistryBuilder().configure("hibernate.cfg.xml").build())
					.getMetadataBuilder().build().buildSessionFactory();

		}


}
