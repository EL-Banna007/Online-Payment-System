public class BankTransferPayment extends Payment{
    private String accountNumber;
    private String bankName;

    public BankTransferPayment(double amount, String accountNumber, String bankName) {
        super(amount);
        this.accountNumber = accountNumber;
        this.bankName = bankName;
    }

    @Override
    public double getAmount() {
        return super.getAmount();
    }

    @Override
    public void processPayment() {
        System.out.println("Processing bank transfer payment of $" + getAmount() +
                " to account: " + accountNumber + " at " + bankName);

    }

    @Override
    public void generateReceipt() {
        super.generateReceipt();
    }
}
