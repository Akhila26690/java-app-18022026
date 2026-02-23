package com.codegnan.javaapp18022026.entity;

public class Employee implements Comparable{
	private int id;
	private String firstName;
	private String lastName;
	
	@Override
	public int compareTo(Object o) {
		Employee currentEmployee = this;
		Employee otherEmployee = (Employee) o;
		
		/*if(currentEmployee.id > otherEmployee.id) {
			return 1;
		}else if(currentEmployee.id < otherEmployee.id) {
			return -1;
		}*/
		/*if(currentEmployee.id < otherEmployee.id) {
			return 1;
		}else if(currentEmployee.id > otherEmployee.id) {
			return -1;
		}*/
	
		
		//return 0;
		return currentEmployee.lastName.compareTo(otherEmployee.lastName);
	}
	
	
	public Employee() {
		
	}

	public Employee(int id, String firstName, String lastName) {
		super();
		this.id = id;
		this.firstName = firstName;
		this.lastName = lastName;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
	
	

}
