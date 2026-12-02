import java.math.BigDecimal;

public class PaymentCalculator {

    public static void main(String[] args) {

        BigDecimal amount = new BigDecimal("15000.00");
        BigDecimal fees = new BigDecimal("250.00");

        BigDecimal totalAmount = calculateTotal(amount, fees);
        BigDecimal netAmount = calculateNetAmount(amount, fees);

        System.out.println("Initial Amount: " + amount);
        System.out.println("Transaction Fees: " + fees);
        System.out.println("Total Amount: " + totalAmount);
        System.out.println("Net Amount: " + netAmount);
    }

    public static BigDecimal calculateTotal(
            BigDecimal amount,
            BigDecimal fees) {

        return amount.add(fees);
    }

    public static BigDecimal calculateNetAmount(
            BigDecimal amount,
            BigDecimal fees) {

        return amount.subtract(fees);
    }
}