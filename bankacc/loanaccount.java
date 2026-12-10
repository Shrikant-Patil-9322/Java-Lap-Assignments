package bankacc;

class loanacc extends account {
    private final int loanAmount;
    private int loanBalance;
    private final double rate = 4.0;

    public loanacc(String name, int id, int loanAmount) {
        super(name, id, 0);
        this.loanAmount = loanAmount;
        this.loanBalance = loanAmount;
    }

    public void repayLoan(int amt) {
        if (amt <= 0 || amt > loanBalance) {
            System.out.println("Loan repayment failed. Enter a valid amount up to Rs. " + loanBalance);
            return;
        }
        loanBalance -= amt;
        addTransaction("Loan repayment Rs. " + amt);
        System.out.println("Repayment received: Rs. " + amt);
        System.out.println("Remaining loan: Rs. " + loanBalance);
    }

    public void calculateInterest() {
        double interest = loanBalance * rate / 100;
        System.out.println("Interest rate: " + rate + "%");
        System.out.println("Estimated annual simple interest: Rs. " + interest);
    }

    @Override
    public void accountInformation() {
        System.out.println("\n--- VJ BANK: LOAN ACCOUNT ---");
        System.out.println("Customer Name: " + getName());
        System.out.println("Customer ID: " + getId());
        System.out.println("Original Loan: Rs. " + loanAmount);
        System.out.println("Remaining Loan: Rs. " + loanBalance);
        System.out.println("Interest Rate: " + rate + "%");
        System.out.println("Date: " + date);
    }

    @Override
    public void showTransactions() {
        super.showTransactions();
        System.out.println("Outstanding loan: Rs. " + loanBalance);
    }
}
