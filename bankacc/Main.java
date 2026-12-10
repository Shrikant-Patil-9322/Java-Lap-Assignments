package bankacc;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<account> accounts = new ArrayList<>();

        accounts.add(new SavingsAccount("Vishu", 101, 10000));
        accounts.add(new CurrentAcc("Rahul", 102, 20000));
        accounts.add(new loanacc("Amit", 103, 100000));

        int choice;
        do {
            System.out.println("\n========== VJ BANK ==========");
            System.out.println("1. Search account");
            System.out.println("2. Show account information");
            System.out.println("3. Deposit money");
            System.out.println("4. Withdraw money");
            System.out.println("5. Transfer money");
            System.out.println("6. Mini statement");
            System.out.println("7. Repay loan");
            System.out.println("8. Calculate interest");
            System.out.println("9. Exit");
            System.out.print("Enter choice: ");

            while (!sc.hasNextInt()) {
                System.out.print("Please enter a number: ");
                sc.next();
            }
            choice = sc.nextInt();

            if (choice == 9) {
                System.out.println("Thank you for using VJ BANK!");
                break;
            }

            switch (choice) {
                case 1: {
                    System.out.print("Enter account ID: ");
                    int id = sc.nextInt();
                    account a = findAccount(accounts, id);
                    if (a == null) System.out.println("Account not found.");
                    else System.out.println("Account found: " + a.getName() + " | ID: " + a.getId());
                    break;
                }
                case 2: {
                    account a = askAccount(sc, accounts);
                    if (a != null) a.accountInformation();
                    break;
                }
                case 3: {
                    account a = askAccount(sc, accounts);
                    if (a != null) {
                        if (a instanceof loanacc) {
                            System.out.println("Deposit is not available for loan accounts.");
                        } else {
                            System.out.print("Enter deposit amount: ");
                            a.deposit(sc.nextInt());
                        }
                    }
                    break;
                }
                case 4: {
                    account a = askAccount(sc, accounts);
                    if (a != null) {
                        if (a instanceof loanacc) {
                            System.out.println("Normal withdrawal is not available for loan accounts.");
                        } else {
                            System.out.print("Enter withdrawal amount: ");
                            a.withdraw(sc.nextInt());
                        }
                    }
                    break;
                }
                case 5: {
                    System.out.print("Sender account ID: ");
                    account sender = findAccount(accounts, sc.nextInt());
                    System.out.print("Receiver account ID: ");
                    account receiver = findAccount(accounts, sc.nextInt());
                    System.out.print("Transfer amount: ");
                    int amount = sc.nextInt();

                    if (sender == null || receiver == null) {
                        System.out.println("Sender or receiver account not found.");
                    } else if (sender == receiver) {
                        System.out.println("Cannot transfer to the same account.");
                    } else if (sender instanceof loanacc || receiver instanceof loanacc) {
                        System.out.println("Transfers are allowed only between savings/current accounts.");
                    } else if (sender.withdraw(amount)) {
                        receiver.deposit(amount);
                        System.out.println("Transfer completed successfully.");
                    } else {
                        System.out.println("Transfer failed.");
                    }
                    break;
                }
                case 6: {
                    account a = askAccount(sc, accounts);
                    if (a != null) a.showTransactions();
                    break;
                }
                case 7: {
                    account a = askAccount(sc, accounts);
                    if (a instanceof loanacc) {
                        System.out.print("Enter repayment amount: ");
                        ((loanacc) a).repayLoan(sc.nextInt());
                    } else if (a != null) {
                        System.out.println("This is not a loan account.");
                    }
                    break;
                }
                case 8: {
                    account a = askAccount(sc, accounts);
                    if (a instanceof SavingsAccount) {
                        System.out.println("Estimated annual interest: Rs. "
                                + ((SavingsAccount) a).calculateInterest());
                    } else if (a instanceof loanacc) {
                        ((loanacc) a).calculateInterest();
                    } else if (a != null) {
                        System.out.println("Interest calculation is not configured for current accounts.");
                    }
                    break;
                }
                default:
                    System.out.println("Invalid choice.");
            }
        } while (true);

        sc.close();
    }

    private static account findAccount(ArrayList<account> accounts, int id) {
        for (account a : accounts) {
            if (a.getId() == id) return a;
        }
        return null;
    }

    private static account askAccount(Scanner sc, ArrayList<account> accounts) {
        System.out.print("Enter account ID: ");
        int id = sc.nextInt();
        account a = findAccount(accounts, id);
        if (a == null) System.out.println("Account not found.");
        return a;
    }
}
