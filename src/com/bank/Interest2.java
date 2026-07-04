package com.bank;

 public class Interest2 extends CurrentAccount {
	 
    private static final double INTEREST_RATE = 2.0;
 
    public Interest2() {
        super(INTEREST_RATE, 10000);
    }
 
    @Override
    public double calculateInterest() {
        if (balance <= 0) {
            System.out.println("  [Interest2] No interest on non-positive balance.");
            return 0;
        }
        double interest = (balance * INTEREST_RATE) / 100.0;
        System.out.printf("  [Interest2] Current Interest @ %.1f%% = Rs. %.2f%n",
                INTEREST_RATE, interest);
        return interest;
    }
}
