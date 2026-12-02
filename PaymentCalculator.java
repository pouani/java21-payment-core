import java.math.BigDecimal;


public class PaymentCalculator {

     public static void main(String[] args) {

        System.out.println("Payment Calculator started.");

        BigDecimal initialAmount = new BigDecimal("15000.00");

        BigDecimal fees = new BigDecimal("250.00");

        BigDecimal totalAmount = calculateTotalAmount(initialAmount, fees);
        System.out.println("Total Amount: " + totalAmount);

        BigDecimal totalAmountAfterFees = calculateTotalAmountAfterFees(initialAmount, fees);
        System.out.println("Total Amount after Fees: " + totalAmountAfterFees);
     }

     // Method to calculate the total amount after fees

     public static BigDecimal calculateTotalAmount(BigDecimal initialAmount, BigDecimal fees) {
        return initialAmount.add(fees);
     }

     public static BigDecimal calculateTotalAmountAfterFees(BigDecimal initialAmount, BigDecimal fees) {
        return initialAmount.subtract(fees);
     }
}