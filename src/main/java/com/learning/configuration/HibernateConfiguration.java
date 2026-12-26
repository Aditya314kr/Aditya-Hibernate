package com.learning.configuration;
import java.util.Properties;

import org.hibernate.SessionFactory;
import org.hibernate.boot.Metadata;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Environment;


public class HibernateConfiguration {

	public static SessionFactory getSessionFactory() {

		
		
		
Properties hibernateProperties = new Properties();
		// key value pair ma value denge configuration file ki properties
// as we deleted our configuration file
		hibernateProperties.put(Environment.DIALECT, "org.hibernate.dialect.MySQLDialect");
		hibernateProperties.put(Environment.JAKARTA_JDBC_URL, "jdbc:mysql://localhost:3306/ducat");
		hibernateProperties.put(Environment.JAKARTA_JDBC_USER, "root");
		hibernateProperties.put(Environment.JAKARTA_JDBC_PASSWORD, "750077");
		hibernateProperties.put(Environment.HBM2DDL_AUTO, "create");
		hibernateProperties.put(Environment.SHOW_SQL, "true");
		hibernateProperties.put(Environment.FORMAT_SQL, "true");
		
		// note: here we add hibernateproperty inside apply settigs
		
//		StandardServiceRegistry ssr = new StandardServiceRegistryBuilder().applySettings(hibernateProperties).build();

		
		// note: here we add method of addAnnotation jisme entity class ka address pass ha // jo mapping ka kam karti thi
		
//		Metadata metadata = new MetadataSources(ssr).addAnnotatedClass(com.learning.entity.Employee.class).getMetadataBuilder().build();
//
//		SessionFactory factory = metadata.buildSessionFactory();

//		return factory;
	
return new MetadataSources(new StandardServiceRegistryBuilder().applySettings(hibernateProperties).build())
		.addAnnotatedClasses(com.learning.entity.Employee.class,com.learning.entity.Address.class)
				.getMetadataBuilder().build().buildSessionFactory();
	}
}
