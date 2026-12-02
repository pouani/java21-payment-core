import java.math.BigDecimal;
import java.math.RoundingMode;


public class PaymentProcessor {


    public static void main(String[] args) {

        System.out.println("Payment Processorr started.");

        BigDecimal initialAmount = new BigDecimal("100000.00");
        BigDecimal rate = new BigDecimal("1.5");

        System.out.println("Initial Amount: " + initialAmount);
        System.out.println("Rate: " + rate + "%");

        BigDecimal feesAmount = calculateFeesAmount(initialAmount, rate);

        BigDecimal VAT = new BigDecimal("19.25");
        System.out.println("VAT: " + VAT + "%");

        BigDecimal vatAmount = calculateTvaAmount(feesAmount, VAT);
        System.out.println("VAT Amount: " + vatAmount);

        BigDecimal totalsFeesAmount = calculateTotalFeesAmount(feesAmount, vatAmount);
        System.out.println("Total Fees Amount: " + totalsFeesAmount);

        BigDecimal amountToPay = calculateAmountToPay(initialAmount, totalsFeesAmount);
        System.out.println("Amount to Pay: " + amountToPay);

    }

    public static BigDecimal calculateFeesAmount(BigDecimal initialAmount, BigDecimal rate) {
        BigDecimal feesAmount = rate.multiply(initialAmount).divide(
            new BigDecimal("100"),
            2,
            RoundingMode.HALF_UP
        );
        return feesAmount;
    }

    public static BigDecimal calculateTvaAmount(BigDecimal feesAmount, BigDecimal vatRate) {
        BigDecimal vatAmounts = vatRate.multiply(feesAmount).divide(new BigDecimal("100"), 2, RoundingMode.HALF_UP);
        return vatAmounts;
    }

    public static BigDecimal calculateTotalFeesAmount(BigDecimal feesAmount, BigDecimal vatAmount) {
        BigDecimal totalsFeesAmount = feesAmount.add(vatAmount);
        return totalsFeesAmount;
    }

    public static BigDecimal calculateAmountToPay(BigDecimal initialAmount, BigDecimal totalFeesAmount) {
        BigDecimal amountToPays = initialAmount.subtract(totalFeesAmount);
        return amountToPays;
    }
}