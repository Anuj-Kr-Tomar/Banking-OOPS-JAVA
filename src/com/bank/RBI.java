package com.bank;

public interface RBI { 
	
	    double MIN_INTEREST_SAVINGS = 4.0;  // 4% minimum for savings
	    double MIN_INTEREST_CURRENT = 2.0;  // 2% minimum for current
	    double MAX_WITHDRAWAL_LIMIT  = 50000.0;
	    double MIN_BALANCE_SAVINGS   = 1000.0;
	    double MIN_BALANCE_CURRENT   = 500.0;
	 
	    double calculateInterest();
}
