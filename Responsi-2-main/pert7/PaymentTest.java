public class PaymentTest {
    public static void main(String[] args) {
        System.out.println("=== PROGRAM SISTEM PEMBAYARAN (E-WALLET) ==="); // [cite: 28]

        // Membuat objek EWalletPayment [cite: 24]
        // Sesuai output contoh: Saldo 150.000, Pembayaran 50.000
        EWalletPayment ovo = new EWalletPayment("OVO", 50000, 150000); 

        // Menampilkan Saldo Awal [cite: 28]
        System.out.println("Saldo awal: " + (int)ovo.getBalance());

        // Memproses Pembayaran [cite: 25, 29]
        ovo.processPayment();

        // Menampilkan Sisa Saldo [cite: 30]
        System.out.println("Sisa saldo: " + (int)ovo.getBalance());

        // Menampilkan Detail Transaksi [cite: 31]
        System.out.println(ovo.getPaymentDetails());
    }
}