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

import java.util.ArrayList;
import java.util.List;

public class Main {
	public static void main(String[] args) {
		Employee employee1 = new Employee("Aditya", "Male", 9000);
		
		Address address1 = new Address( "Meerut", "UP");
		Address address2 = new Address( "gzb", "UP");
		Address address3 = new Address( "noida", "UP");
		Address address4 = new Address( "mawana", "UP");
		 
		// setaddress of the employee1
		
		
		address1.setEmployee(employee1);
		address2.setEmployee(employee1);
		address3.setEmployee(employee1);
		address4.setEmployee(employee1);
		
		
		
		
		
// this is use to add address  we can also use listof method		
//		List<Address> listofadds=new ArrayList<>();
//		listofadds.add(address1);
//		listofadds.add(address2);
//		listofadds.add(address3);
//		listofadds.add(address4);
		
		
		
		List<Address> listofadds = List.of(address1,address2,address3,address4);
		
		// here we set address hence  isse foreign key wale col ma address wala 
		// ka primary mey aajayega 
		employee1.setAddress(listofadds);

		
	SessionFactory sessionFactory = HibernateConfiguration.getSessionFactory();

	Session session = sessionFactory.openSession();
	
	Transaction transaction = session.beginTransaction();

	
	



	
	session.persist(employee1);
	session.persist(address1);
	session.persist(address2);
	session.persist(address3);
	session.persist(address4);

	Employee employee= session.find(Employee.class, 1);
System.out.println(employee);
System.out.println(employee.getAddress());







Address add1 = session.find(Address.class, 1);
Address add2 = session.find(Address.class, 2);
Address add3 = session.find(Address.class, 3);
Address add4 = session.find(Address.class, 4);

System.out.println(add1);
System.out.println(add1.getEmployee());

System.out.println(add2);
System.out.println(add2.getEmployee());

System.out.println(add3);
System.out.println(add3.getEmployee());

System.out.println(add4);
System.out.println(add4.getEmployee());




	transaction.commit();
	


	
}
}