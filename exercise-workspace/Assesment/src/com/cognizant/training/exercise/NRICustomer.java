package com.cognizant.training.exercise;

public class NRICustomer extends Customer{
	private String residingCountry;

	public NRICustomer(int customerId, String name, String email, String mobile, String residingCountry) {
		super(customerId, name, email, mobile);
		this.residingCountry = residingCountry;
	}
	
	 @Override
	    void print() {
	            // TODO Auto-generated method stub
	            super.print();
	            System.out.println("Residing Country:" +residingCountry);
	    }

	         
	        @Override
	        public String toString() {
	                return "NRICustomer [residingCountry=" + residingCountry + "]";
	        }
	}
	


