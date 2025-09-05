import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
       ArrayList<Payment> payments = new ArrayList<>();
        payments.add(new CreditCardPayment(100.0, "1234567890123456", "123", "12/25"));
        payments.add(new PayPalPayment(50.0, "user@example.com", "password123"));
        payments.add(new BankTransferPayment(200.0, "987654321", "MyBank"));
        PaymentProcessor processor = new PaymentProcessor();
        processor.processPayments(payments);


    }
}