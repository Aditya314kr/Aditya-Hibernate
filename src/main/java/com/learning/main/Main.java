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
import com.learning.entity.Employee;
import java.util.List;

public class Main {
	public static void main(String[] args) {
 Employee e= new Employee();
 

	SessionFactory sessionFactory = HibernateConfiguration.getSessionFactory();

	Session session = sessionFactory.openSession();
	
	Transaction transaction = session.beginTransaction();

	//session.persist(e);

//	transaction.commit();
	
	
	// 3 method use to fetch data are get,find,load
	
	/* use get
	Employee employee= session.get(Employee.class,3);
	System.out.println(employee);
	*/
	
	
	/* use find
		Employee employee= session.find(Employee.class,3);
	System.out.println(employee);
	 */
	
	
	/* use load
session.load(e,2);
	System.out.println(e);
 */
	
	
	
//	using hql
//	Query query = session.createQuery("from hclemp",Employee.class);
//	List list = query.list(); 
//or List list = query.getResultList();   

//	System.out.println(list);
	
	// * using hql pagination or kaha se kaha tak traversal karna ha 
	//query.setFirstResult(3);
//	query.setMaxResults(5);
	
	//List list = query.list(); 
//	System.out.println(list);
	
	/* using mutation query for update the data into table
	
	
	MutationQuery mutationQuery = session.createMutationQuery("update hclemp set name = :n , gender=:g where id = :i");
	
	mutationQuery.setParameter("n", "Pradhan Ji");
	mutationQuery.setParameter("g", "male");
	mutationQuery.setParameter("i", 6);
	mutationQuery.executeUpdate();
	transaction.commit();
	*/
	
	/*
	// delete ke liya data from table
	MutationQuery mutationQuery = session.createMutationQuery("delete from hclemp where id = :i");

	mutationQuery.setParameter("i", 7);

	mutationQuery.executeUpdate();
  transaction.commit();
	*/
	
	
// ya max name find ke liya
	Query q = session.createQuery("select max(name) from hclemp");

	List list = q.getResultList();

	System.out.println(list);
//	sessionFactory.close();
	
 
 // session factory ko close kar diya karne ke badh end ma voh destroy kar deta ha table 
 sessionFactory.close();
}
}