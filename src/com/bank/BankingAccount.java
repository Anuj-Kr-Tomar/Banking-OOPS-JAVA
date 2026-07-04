package com.bank;

import java.util.Scanner;

public abstract class BankingAccount {
	
	    protected String custName;
	    protected String accountNumber;
	    protected double balance;
	 
	    // ----- Non-abstract methods -----
	    public void inputCustData(Scanner sc) {
	        System.out.print("  Enter Customer Name    : ");
	        custName = sc.nextLine();
	        System.out.print("  Enter Account Number   : ");
	        accountNumber = sc.nextLine();
	        System.out.print("  Enter Opening Balance  : ");
	        balance = sc.nextDouble();
	        sc.nextLine(); // consume newline
	    }
	 
	    public void showCustData() {
	        System.out.println("  +----------------------------------+");
	        System.out.println("  Customer Name    : " + custName);
	        System.out.println("  Account Number   : " + accountNumber);
	        System.out.printf ("  Current Balance  : Rs. %.2f%n", balance);
	        System.out.println("  +----------------------------------+");
	    }
	 
	    
	    public String getAccountNumber() { return accountNumber; }
	    public String getCustName()      { return custName; }
	    
	    // ----- Abstract methods -----
	    public abstract void deposit(double amount);
	    public abstract void withdraw(double amount);
}
