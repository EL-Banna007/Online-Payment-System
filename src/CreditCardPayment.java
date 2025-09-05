public class CreditCardPayment extends RefundablePayment implements SecureTransaction {
    private String cardNumber;
    private String cvv;
    private String expiryDate;

    public CreditCardPayment(double amount, String cardNumber, String cvv, String expiryDate) {
        super(amount);
        this.cardNumber = cardNumber;
        this.cvv = cvv;
        this.expiryDate = expiryDate;
    }


    @Override
    public boolean authenticateUser() {
        System.out.println("Authenticating credit card user with CVV: " + cvv);
        return cvv != null && cvv.length() == 3;
    }

    @Override
    public boolean validateTransaction() {
        System.out.println("Validating credit card transaction for card: " + cardNumber);

        return cardNumber != null && cardNumber.length() >= 13 && expiryDate != null;
    }

    @Override
    public double getAmount() {
        return super.getAmount();
    }

    @Override
    public void processPayment() {
        System.out.println("Processing credit card payment of $" + getAmount() + " with card: " + cardNumber);
    }

    @Override
    public void generateReceipt() {
        super.generateReceipt();

    }

    @Override
    public void refund() {
        System.out.println("Refunding $" + getAmount() + " to credit card: " + cardNumber);

    }
}
