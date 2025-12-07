public interface PaymentMethod {
    // Memproses transaksi pembayaran
    void processPayment();

    // Mengembalikan informasi transaksi
    String getPaymentDetails();

    // Mengembalikan biaya transaksi
    double getTransactionFee();

    // Mengembalikan saldo
    double getBalance();
}