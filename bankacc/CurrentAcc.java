package bankacc;

class CurrentAcc extends account {
    private final int overdraftLimit = 3000;

    public CurrentAcc(String name, int id, int bal) {
        super(name, id, bal);
    }

    @Override
    public boolean withdraw(int amt) {
        if (amt <= 0) {
            System.out.println("Please enter a valid amount.");
            return false;
        }
        if (amt > bal + overdraftLimit) {
            System.out.println("Transaction failed. Overdraft limit exceeded.");
            System.out.println("Maximum available withdrawal: Rs. " + (bal + overdraftLimit));
            return false;
        }
        bal -= amt;
        addTransaction("Withdrawn Rs. " + amt);
        System.out.println("Withdrawal successful. Available balance: Rs. " + bal);
        System.out.println("Overdraft used: Rs. " + Math.max(0, -bal));
        System.out.println("Remaining overdraft: Rs. " + (overdraftLimit - Math.max(0, -bal)));
        return true;
    }

    @Override
    public void accountInformation() {
        super.accountInformation();
        System.out.println("Account Type: CURRENT");
        System.out.println("Overdraft Limit: Rs. " + overdraftLimit);
        System.out.println("Overdraft Used: Rs. " + Math.max(0, -bal));
        System.out.println("Available Overdraft: Rs. "
                + (overdraftLimit - Math.max(0, -bal)));
    }
}
