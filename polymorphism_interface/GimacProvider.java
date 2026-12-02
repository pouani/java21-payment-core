

public class GimacProvider implements PaymentProvider {

    @Override
    public void processPayment(Payment payment) {
        System.out.println("Processing payment with GIMAC...");

        System.out.println("Reference: " + payment.getReference());
        System.out.println("Amount: " + payment.getAmount());
    }
}