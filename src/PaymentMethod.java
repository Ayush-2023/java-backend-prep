enum PaymentMethod {
    UPI(0.0), NET_BANKING(1.0), CARD(2.0);
    private final double feePercent;

    PaymentMethod(double feePercent) {
        this.feePercent = feePercent;
    }

    double fee(double amount) {
        return amount * feePercent / 100;
    }
}
