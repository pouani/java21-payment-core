
import java.math.BigDecimal;

public class Main {

    public static void main(String[] args) {

        String application = "Payment Core";

        Payment payment1 = new Payment(
            "REF123456",
            new BigDecimal("15000.00"),
            new BigDecimal("250.00"),
            PaymentStatus.PENDING
        );

        Payment payment2 = new Payment(
            "REF123457",
            new BigDecimal("100000.00"),
            new BigDecimal("250.00"),
            PaymentStatus.PENDING
        );

        payment1.markAsProcessing();

        displayPayment(payment1);
        displayPayment(payment2);

        System.out.println("\nAfter status update payment1:");

        displayPayment(payment1);
    }

    public static void displayPayment(Payment payment) {

        System.out.println("----------------------");
        System.out.println("Reference: " + payment.getReference());
        System.out.println("Amount: " + payment.getAmount());
        System.out.println("Fees: " + payment.getFees());
        System.out.println("Status: " + payment.getStatus());
    }
}
