package com.cognizant.training.exercise;

public class Account {
	private int accountNo;
	private double balance;
	

	public Account(int accountNo, double balance) {
		super();
		this.accountNo = accountNo;
		this.balance = balance;
	}
	public void deposit(double amount) throws InvalidAmountException{
		if(amount<100) {
			throw new InvalidAmountException("Amount must be above 100 for deposit");
		}
		this.balance+=amount;
	}
	
	public void withdraw(double amount) throws InvalidAmountException{
		if(amount<100) {
			throw new InvalidAmountException("Amount must be above 100 for withdraw");
			
		}
		if(amount>balance) {
			throw new InvalidAmountException("Amount Exceeds current balance for withdraw");
			
		}
		this.balance-=amount;
		
	}
	


	public static void main(String[] args) {
		Account account=new Account(123,1000.0);
		System.out.println("Initial Account. "+account);
		try {
			account.deposit(500);
			System.out.println("After depositing 500: "+account);
			account.withdraw(300);
			System.out.println("After withdraw 300: "+account);
			account.deposit(90);
			System.out.println("After depositing 90: "+account);	
		} catch(InvalidAmountException e) {
			System.out.println("Exception: "+e.getMessage());
		}
		
		
		
		
	}
	

}
