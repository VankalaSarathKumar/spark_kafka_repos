package com.cognizant.training.exercise;

public class Customer {
	private int customerId;
	private String name;
	private String email;
	private String mobile;
	public Customer(int customerId, String name, String email, String mobile) {
		super();
		this.customerId = customerId;
		this.name = name;
		this.email = email;
		this.mobile = mobile;
	}
	 void print()
	    {
	            System.out.println("Customer ID:" +customerId);
	            System.out.println("Name:" +name);
	            System.out.println("Email:" +email);
	            System.out.println("Mobile:" +mobile);
	            
	    }
}
