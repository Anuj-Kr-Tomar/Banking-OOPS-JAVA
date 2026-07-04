package com.bank;

public class CurrentAccount extends BankingAccount implements RBI {

	private double interestRate;
    private double overdraftLimit;
 
    public CurrentAccount() {
        this.interestRate  = MIN_INTEREST_CURRENT;
        this.overdraftLimit = 0;
    }
 
    public CurrentAccount(double interestRate, double overdraftLimit) {
        this.interestRate  = Math.max(interestRate, MIN_INTEREST_CURRENT);
        this.overdraftLimit = overdraftLimit;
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
        // Current accounts can go below zero up to overdraft limit
        if ((balance - amount) < -overdraftLimit) {
            System.out.printf("  [DENIED] Exceeds overdraft limit. Available: Rs. %.2f%n",
                    balance + overdraftLimit);
        } else {
            balance -= amount;
            System.out.printf("  [SUCCESS] Withdrawn Rs. %.2f | New Balance: Rs. %.2f%n", amount, balance);
        }
    }
 
    // TASK #4
    @Override
    public double calculateInterest() {
        if (balance <= 0) return 0;
        return (balance * interestRate) / 100.0;
    }
 
    public void showCustData() {
        System.out.println("  Account Type     : Current Account");
        super.showCustData();
        System.out.printf("  Interest Rate    : %.1f%% p.a. (RBI min: %.1f%%)%n",
                interestRate, MIN_INTEREST_CURRENT);
        System.out.printf("  Annual Interest  : Rs. %.2f%n", calculateInterest());
        System.out.printf("  Overdraft Limit  : Rs. %.2f%n", overdraftLimit);
        System.out.println("  +----------------------------------+");
    }

}
