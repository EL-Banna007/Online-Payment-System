import java.util.ArrayList;

public class PaymentProcessor {

    public void processPayments(ArrayList<Payment> payments) {
        for (Payment payment : payments) {
            System.out.println("\n--- Processing Payment ---");

            if (payment instanceof SecureTransaction) {
                SecureTransaction securePayment = (SecureTransaction) payment;

                if (!securePayment.authenticateUser()) {
                    System.out.println("Authentication failed. Payment aborted.");
                    continue;
                }

                if (!securePayment.validateTransaction()) {
                    System.out.println("Transaction validation failed. Payment aborted.");
                    continue;
                }
            }

            payment.processPayment();
            payment.generateReceipt();

            if (payment instanceof RefundablePayment) {
                RefundablePayment refundablePayment = (RefundablePayment) payment;
                refundablePayment.refund();
            }
        }
    }






}
