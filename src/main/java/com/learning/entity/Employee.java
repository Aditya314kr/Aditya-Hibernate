package com.learning.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import java.util.List;


// entity ma hamari table ka name aaata ha
@Entity(name="hclemp")

public class Employee {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY) // after using this id dena ki jarurat nahi constuctor ma or main ma 
	private int id;
	private String name,gender;
	private int salary;

	
// table ki mapping kar rahe ha yaha address se using one to one 	
	@OneToMany(cascade=CascadeType.ALL)
	private List<Address> address;
//	argument cont
	public Employee( String name, String gender, int salary) {
		super();
	//	this.id = id;
		this.name = name;
		this.gender = gender;
		this.salary = salary;
	}
	// no argument cont

	public Employee() {
		super();
		// TODO Auto-generated constructor stub
	}


	
	
	// list jo create ki uske liya getter and setter bana liya humne
	
	public List<Address> getAddress() {
		return address;
	}

	public void setAddress(List<Address> address) {
		this.address = address;
	}

	// gettert & setter
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public int getSalary() {
		return salary;
	}

	public void setSalary(int salary) {
		this.salary = salary;
	}

	
	// to string
	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", gender=" + gender + ", salary=" + salary + "]";
	}
	
	
	
	
	
	
	
	
	
}
