package bankacc;

class SavingsAccount extends account {
    private final int minimumBalance = 1000;
    private final double rate = 4.0;

    public SavingsAccount(String name, int id, int bal) {
        super(name, id, bal);
    }

    @Override
    public boolean withdraw(int amt) {
        if (amt <= 0) {
            System.out.println("Please enter a valid amount.");
            return false;
        }
        if (bal - amt < minimumBalance) {
            System.out.println("Transaction failed. Minimum balance of Rs. "
                    + minimumBalance + " must be maintained.");
            System.out.println("Maximum withdrawable amount: Rs. "
                    + Math.max(0, bal - minimumBalance));
            return false;
        }
        bal -= amt;
        addTransaction("Withdrawn Rs. " + amt);
        System.out.println("Withdrawal successful. Available balance: Rs. " + bal);
        return true;
    }

    public double calculateInterest() {
        return bal * rate / 100;
    }

    @Override
    public void accountInformation() {
        super.accountInformation();
        System.out.println("Account Type: SAVINGS");
        System.out.println("Minimum Balance: Rs. " + minimumBalance);
        System.out.println("Interest Rate: " + rate + "%");
        System.out.println("Estimated annual simple interest: Rs. " + calculateInterest());
    }
}
