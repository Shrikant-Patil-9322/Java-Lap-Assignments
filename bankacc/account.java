package bankacc;

import java.time.LocalDate;
import java.util.ArrayList;

class account {
    private String name;
    private int id;
    protected int bal;
    private ArrayList<String> transactions = new ArrayList<>();
    protected LocalDate date = LocalDate.now();

    public account(String name, int id, int bal) {
        this.name = name;
        this.id = id;
        this.bal = bal;
        transactions.add("Account opened with balance: Rs. " + bal);
    }

    public String getName() { return name; }
    public int getId() { return id; }
    public int getBal() { return bal; }

    protected void addTransaction(String message) {
        transactions.add(date + " - " + message);
    }

    public void deposit(int amt) {
        if (amt < 100) {
            System.out.println("Minimum deposit amount is Rs. 100.");
            return;
        }
        bal += amt;
        addTransaction("Deposited Rs. " + amt);
        System.out.println("Amount deposited. Available balance: Rs. " + bal);
    }

    public boolean withdraw(int amt) {
        if (amt <= 0 || amt > bal) {
            System.out.println("Invalid amount or insufficient balance.");
            return false;
        }
        bal -= amt;
        addTransaction("Withdrawn Rs. " + amt);
        System.out.println("Withdrawal successful. Available balance: Rs. " + bal);
        return true;
    }

    public void showTransactions() {
        System.out.println("\n--- MINI STATEMENT ---");
        System.out.println("Customer: " + name + " | ID: " + id);
        for (String item : transactions) {
            System.out.println(item);
        }
        System.out.println("Current balance: Rs. " + bal);
    }

    public void accountInformation() {
        System.out.println("\n--- ACCOUNT DETAILS ---");
        System.out.println("Customer Name: " + name);
        System.out.println("Customer ID: " + id);
        System.out.println("Balance: Rs. " + bal);
        System.out.println("Date: " + date);
    }
}
