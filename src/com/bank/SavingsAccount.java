package com.bank;

public class SavingsAccount extends BankingAccount  implements RBI{

	 private double interestRate; // can be >= 4%
	 
	    public SavingsAccount() {
	        this.interestRate = MIN_INTEREST_SAVINGS; // default RBI minimum
	    }
	 
	    public SavingsAccount(double interestRate) {
	        // Bank may set rate >= RBI minimum
	        this.interestRate = Math.max(interestRate, MIN_INTEREST_SAVINGS);
	    }
	 
	    // TASK #1 - withdraw() overridden: prevents balance falling below 1000
	    @Override
	    public void withdraw(double amount) {
	        if (amount <= 0) {
	            System.out.println("  [ERROR] Withdrawal amount must be positive.");
	            return;
	        }
	        if (amount > RBI.MAX_WITHDRAWAL_LIMIT) {
	            System.out.printf("  [RBI LIMIT] Max withdrawal per transaction: Rs. %.2f%n",
	                    RBI.MAX_WITHDRAWAL_LIMIT);
	            return;
	        }
	        if ((balance - amount) < RBI.MIN_BALANCE_SAVINGS) {
	            System.out.printf("  [DENIED] Cannot withdraw. Minimum balance of Rs. %.2f must be maintained.%n",
	                    RBI.MIN_BALANCE_SAVINGS);
	        } else {
	            balance -= amount;
	            System.out.printf("  [SUCCESS] Withdrawn Rs. %.2f | New Balance: Rs. %.2f%n", amount, balance);
	        }
	    }
	 
	    @Override
	    public void deposit(double amount) {
	        if (amount <= 0) {
	            System.out.println("  [ERROR] Deposit amount must be positive.");
	            return;
	        }
	        balance += amount;
	        System.out.printf("  [SUCCESS] Deposited Rs. %.2f | New Balance: Rs. %.2f%n", amount, balance);
	    }
	 
	    // TASK #4 - calculateInterest() from RBI interface
	    @Override
	    public double calculateInterest() {
	        double interest = (balance * interestRate) / 100.0;
	        return interest;
	    }
	 
	    public double getInterestRate() { return interestRate; }
	 
	    public void showCustData() {
	        System.out.println("  Account Type     : Savings Account");
	        super.showCustData();
	        System.out.printf("  Interest Rate    : %.1f%% p.a. (RBI min: %.1f%%)%n",
	                interestRate, MIN_INTEREST_SAVINGS);
	        System.out.printf("  Annual Interest  : Rs. %.2f%n", calculateInterest());
	        System.out.println("  +----------------------------------+");
	    }

}
