package Service;

public class Payment implements PaymentService {

    @Override
    public String makePayment(PaymentDetails payment) {

        if (payment.getAmount() <= 0) {
            return "Invalid Payment Amount";
        }

        String mode = payment.getPaymentMode();

        if ("UPI".equals(mode)) {
            return "Payment successful using UPI";
        }
        else if ("Card".equals(mode)) {
            return "Payment successful using Card";
        }
        else if ("Net Banking".equals(mode)) {
            return "Payment successful using Net Banking";
        }
        else if ("Cash on Delivery".equals(mode)) {
            return "Cash on Delivery selected";
        }
        else if ("Wallet".equals(mode)) {
            return "Payment successful using Wallet";
        }
        else {
            return "Invalid payment method";
        }
    }
}

