public class PayPalPayment extends RefundablePayment implements SecureTransaction{

    private String email;
    private String password;

    public PayPalPayment(double amount, String email, String password) {
        super(amount);
        this.email = email;
        this.password = password;
    }

    @Override
    public double getAmount() {
        return super.getAmount();
    }

    @Override
    public void refund() {
        System.out.println("Refunding $" + getAmount() + " to PayPal account: " + email);

    }

    @Override
    public void processPayment() {
        System.out.println("Processing PayPal payment of $" + getAmount() + " for email: " + email);

    }

    @Override
    public void generateReceipt() {
        super.generateReceipt();
    }

    @Override
    public boolean authenticateUser() {
        System.out.println("Authenticating PayPal user with email: " + email);
        return email != null && email.contains("@") && password != null && password.length() >= 6;
    }

    @Override
    public boolean validateTransaction() {
        System.out.println("Validating PayPal transaction for email: " + email);
        return email != null && email.contains("@");
    }
}
