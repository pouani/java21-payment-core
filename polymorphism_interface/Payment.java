import java.math.BigDecimal;

public class Payment {
    private String reference;
    private BigDecimal amount;
    private BigDecimal fees;
    private PaymentStatus status;

    public Payment(String reference, BigDecimal amount, BigDecimal fees, PaymentStatus status) {

        this.reference = reference;
        this.amount = amount;
        this.fees = fees;
        this.status = status;
    }

     public BigDecimal getAmount() {
            return amount;
        }

        public String getReference() {
            return reference;
        }

        public BigDecimal getFees() {
            return fees;
        }

        public PaymentStatus getStatus() {
            return status;
        }

        public String markAsProcessing() {
            if (this.status == PaymentStatus.PENDING) {
                this.status = PaymentStatus.PROCESSING;
            } else {
                throw new IllegalStateException("Payment cannot be marked as processing. It must be in PENDING status.");
            }
            return "Payment marked as processing.";
        }

        public String markAsSuccessful() {
            if (this.status == PaymentStatus.PROCESSING) {
                this.status = PaymentStatus.SUCCESS;
            } else {
                throw new IllegalStateException("Payment cannot be marked as successful. It must be in PROCESSING status.");
            }
            return "Payment marked as successful.";
        }

        public void markAsFailed() {
            if (this.status == PaymentStatus.PROCESSING) {
                this.status = PaymentStatus.FAILED;
            } else {
                throw new IllegalStateException(
                    "Payment cannot be marked as failed. It must be in PROCESSING status."
                );
            }
        }

}