

public class PaymentService {
    private final PaymentProvider paymentProvider;

    public PaymentService(PaymentProvider paymentProvider) {
        this.paymentProvider = paymentProvider;
    }

    public void processPayment(Payment payment) {
        paymentProvider.processPayment(payment);
    }
}