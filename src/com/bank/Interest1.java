package com.bank;

public class Interest1 extends SavingsAccount {
	 private static final double INTEREST_RATE = 4.0;
	 
	    public Interest1() {
	        super(INTEREST_RATE);
	    }
	 
	    @Override
	    public double calculateInterest() {
	        double interest = (balance * INTEREST_RATE) / 100.0;
	        System.out.printf("  [Interest1] Savings Interest @ %.1f%% = Rs. %.2f%n",
	                INTEREST_RATE, interest);
	        return interest;
	    }
}
