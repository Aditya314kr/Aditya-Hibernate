package com.learning.main;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.boot.Metadata;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.MutationQuery;
import org.hibernate.query.Query;

import com.learning.configuration.HibernateConfiguration;
import com.learning.entity.Address;
import com.learning.entity.Employee;
import java.util.List;

public class Main {
	public static void main(String[] args) {
		Employee employee1 = new Employee("Vimal", "Male", 9000);
		
		Address address1 = new Address( "Noida", "UP");
 
		// here we set address hence  isse foreign key wale col ma address wala 
		// ka primary mey aajayega 
		employee1.setAddress(address1);

		// here we set employee hence  isse foreign key wale col ma employeeid   
				// ka primary mey aajayega 
		address1.setEmployee(employee1);
	SessionFactory sessionFactory = HibernateConfiguration.getSessionFactory();

	Session session = sessionFactory.openSession();
	
	Transaction transaction = session.beginTransaction();


	session.persist(employee1);
	session.persist(address1);


	transaction.commit();
	// we call find method to fetch data also we use getter to get address
	Employee employee = session.find(Employee.class, 1);
	System.out.println(employee);
	System.out.println(employee.getAddress());

 
	
	// check at consloe ki address wale part and getemployee using get
	
	
	Address address = session.find(Address.class, 1);
	System.out.println(address);
	System.out.println(address.getEmployee());
	
	
	
	
	
	
	
	
	
	
 // session factory ko close kar diya karne ke badh end ma voh destroy kar deta ha table 
 sessionFactory.close();
}
}