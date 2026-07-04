package com.bank;

import java.util.ArrayList;
import java.util.Scanner;

public class BankingSystem {
	 
    static Scanner sc = new Scanner(System.in);
 
    // *** Multiple accounts stored in ArrayLists ***
    static ArrayList<SavingsAccount> savingsList = new ArrayList<>();
    static ArrayList<CurrentAccount> currentList = new ArrayList<>();
 
    public static void main(String[] args) {
        printHeader();
        int choice;
        do {
            printMainMenu();
            System.out.print("  Enter your choice: ");
            choice = sc.nextInt(); sc.nextLine();
            switch (choice) {
                case 1 -> createSavingsAccount();
                case 2 -> createCurrentAccount();
                case 3 -> selectAndOperateSavings();
                case 4 -> selectAndOperateCurrent();
                case 5 -> listAllAccounts();
                case 6 -> showInterestDemo();
                case 7 -> showRBIGuidelines();
                case 0 -> System.out.println("\n  Thank you for banking with us. Goodbye!\n");
                default -> System.out.println("  [!] Invalid choice.");
            }
        } while (choice != 0);
        sc.close();
    }
 
    static void printHeader() {
        System.out.println("\n  ========================================");
        System.out.println("       JAVA BANKING SYSTEM v2.0          ");
        System.out.println("    Multi-Account | OOP | RBI Compliant   ");
        System.out.println("  ========================================");
    }
 
    static void printMainMenu() {
        System.out.println("\n  ======= MAIN MENU =======");
        System.out.println("  1. Create Savings Account");
        System.out.println("  2. Create Current Account");
        System.out.println("  3. Savings Account Operations");
        System.out.println("  4. Current Account Operations");
        System.out.println("  5. List All Accounts");
        System.out.println("  6. Interest Calculation Demo");
        System.out.println("  7. RBI Guidelines");
        System.out.println("  0. Exit");
        System.out.println("  ==========================");
    }
 
    // ---- Create Savings ----
    static void createSavingsAccount() {
        System.out.println("\n  --- New Savings Account ---");
        SavingsAccount acc = new SavingsAccount();
        acc.inputCustData(sc);
        savingsList.add(acc);
        System.out.println("  [OK] Account created! Total savings accounts: " + savingsList.size());
        acc.showCustData();
    }
 
    // ---- Create Current ----
    static void createCurrentAccount() {
        System.out.println("\n  --- New Current Account ---");
        CurrentAccount acc = new CurrentAccount();
        acc.inputCustData(sc);
        currentList.add(acc);
        System.out.println("  [OK] Account created! Total current accounts: " + currentList.size());
        acc.showCustData();
    }
 
    // ---- Pick a Savings account then operate ----
    static void selectAndOperateSavings() {
        SavingsAccount acc = pickSavingsAccount();
        if (acc == null) return;
        accountMenu(acc);
    }
 
    // ---- Pick a Current account then operate ----
    static void selectAndOperateCurrent() {
        CurrentAccount acc = pickCurrentAccount();
        if (acc == null) return;
        accountMenu(acc);
    }
 
    // ---- Numbered picker for savings ----
    static SavingsAccount pickSavingsAccount() {
        if (savingsList.isEmpty()) {
            System.out.println("  [!] No savings accounts found. Create one first.");
            return null;
        }
        System.out.println("\n  --- Select Savings Account ---");
        for (int i = 0; i < savingsList.size(); i++) {
            SavingsAccount a = savingsList.get(i);
            System.out.printf("  %d. %-20s [%s]  Rs. %.2f%n",
                    i + 1, a.getCustName(), a.getAccountNumber(), a.balance);
        }
        System.out.print("  Enter number (0 to cancel): ");
        int idx = sc.nextInt(); sc.nextLine();
        if (idx == 0) return null;
        if (idx < 1 || idx > savingsList.size()) {
            System.out.println("  [!] Invalid selection."); return null;
        }
        return savingsList.get(idx - 1);
    }
 
    // ---- Numbered picker for current ----
    static CurrentAccount pickCurrentAccount() {
        if (currentList.isEmpty()) {
            System.out.println("  [!] No current accounts found. Create one first.");
            return null;
        }
        System.out.println("\n  --- Select Current Account ---");
        for (int i = 0; i < currentList.size(); i++) {
            CurrentAccount a = currentList.get(i);
            System.out.printf("  %d. %-20s [%s]  Rs. %.2f%n",
                    i + 1, a.getCustName(), a.getAccountNumber(), a.balance);
        }
        System.out.print("  Enter number (0 to cancel): ");
        int idx = sc.nextInt(); sc.nextLine();
        if (idx == 0) return null;
        if (idx < 1 || idx > currentList.size()) {
            System.out.println("  [!] Invalid selection."); return null;
        }
        return currentList.get(idx - 1);
    }
 
    // ---- Operations menu (works for any BankAccount) ----
    static void accountMenu(BankingAccount acc) {
        int ch;
        do {
            System.out.println("\n  --- " + acc.getCustName() + " [" + acc.getAccountNumber() + "] ---");
            System.out.println("  1. Show Details");
            System.out.println("  2. Deposit");
            System.out.println("  3. Withdraw");
            System.out.println("  4. Calculate Interest");
            System.out.println("  0. Back to Main Menu");
            System.out.print("  Choice: ");
            ch = sc.nextInt(); sc.nextLine();
            switch (ch) {
                case 1 -> acc.showCustData();
                case 2 -> { System.out.print("  Amount: Rs. "); acc.deposit(sc.nextDouble()); sc.nextLine(); }
                case 3 -> { System.out.print("  Amount: Rs. "); acc.withdraw(sc.nextDouble()); sc.nextLine(); }
                case 4 -> {
                    if (acc instanceof RBI r)
                        System.out.printf("  Annual Interest: Rs. %.2f%n", r.calculateInterest());
                    else
                        System.out.println("  [!] Interest not applicable.");
                }
                case 0 -> System.out.println("  Returning to main menu...");
                default -> System.out.println("  [!] Invalid option.");
            }
        } while (ch != 0);
    }
 
    // ---- List all accounts ----
    static void listAllAccounts() {
        System.out.println("\n  ===== ALL ACCOUNTS =====");
        if (savingsList.isEmpty() && currentList.isEmpty()) {
            System.out.println("  No accounts created yet."); return;
        }
        if (!savingsList.isEmpty()) {
            System.out.println("\n  >> Savings Accounts (" + savingsList.size() + "):");
            for (int i = 0; i < savingsList.size(); i++) {
                SavingsAccount a = savingsList.get(i);
                System.out.printf("  %d. %-20s [%s]  Balance: Rs. %.2f%n",
                        i + 1, a.getCustName(), a.getAccountNumber(), a.balance);
            }
        }
        if (!currentList.isEmpty()) {
            System.out.println("\n  >> Current Accounts (" + currentList.size() + "):");
            for (int i = 0; i < currentList.size(); i++) {
                CurrentAccount a = currentList.get(i);
                System.out.printf("  %d. %-20s [%s]  Balance: Rs. %.2f%n",
                        i + 1, a.getCustName(), a.getAccountNumber(), a.balance);
            }
        }
    }
 
    // ---- Interest Demo (Task #3) ----
    static void showInterestDemo() {
        System.out.println("\n  ===== Interest Subclasses Demo (Task #3) =====");
 
        Interest1 i1 = new Interest1();
        i1.custName = "Demo Savings"; i1.accountNumber = "SAV-001"; i1.balance = 50000;
        System.out.println("\n  [Interest1 - SavingsAccount @ 4%]");
        i1.calculateInterest();
        i1.showCustData();
 
        Interest2 i2 = new Interest2();
        i2.custName = "Demo Current"; i2.accountNumber = "CUR-001"; i2.balance = 80000;
        System.out.println("\n  [Interest2 - CurrentAccount @ 2%]");
        i2.calculateInterest();
        i2.showCustData();
    }
 
    // ---- RBI Guidelines (Task #4) ----
    static void showRBIGuidelines() {
        System.out.println("\n  ===== RBI Interface Guidelines (Task #4) =====");
        System.out.println("  +------------------------------------------+");
        System.out.printf ("  Min Interest (Savings)  : %.1f%% p.a.%n",  RBI.MIN_INTEREST_SAVINGS);
        System.out.printf ("  Min Interest (Current)  : %.1f%% p.a.%n",  RBI.MIN_INTEREST_CURRENT);
        System.out.printf ("  Min Balance  (Savings)  : Rs. %.2f%n",     RBI.MIN_BALANCE_SAVINGS);
        System.out.printf ("  Min Balance  (Current)  : Rs. %.2f%n",     RBI.MIN_BALANCE_CURRENT);
        System.out.printf ("  Max Withdrawal per txn  : Rs. %.2f%n",     RBI.MAX_WITHDRAWAL_LIMIT);
        System.out.println("  +------------------------------------------+");
    }
}
 