import java.math.BigDecimal;

public class Main {

    public static void main(String[] args) {
        PaymentProvider provider = new OrangeMoneyProvider();
        PaymentService paymentService = new PaymentService(provider);

        Payment payment  = new Payment(
            "REF123456",
            new BigDecimal("10000.00"),
            new BigDecimal("250.00"),
            PaymentStatus.PENDING
        );

        paymentService.processPayment(payment);

        provider = new GimacProvider();

        paymentService = new PaymentService(provider);

        payment  = new Payment(
            "REF654321",
            new BigDecimal("5000.00"),
            new BigDecimal("150.00"),
            PaymentStatus.PENDING
        );
        paymentService.processPayment(payment);
    }
}