public class EWalletPayment implements PaymentMethod {
    // Atribut sesuai spesifikasi [cite: 14-17]
    private String namaLayanan;
    private double nominalPembayaran;
    private double saldo;

    // Constructor untuk mengisi nilai atribut [cite: 18]
    public EWalletPayment(String namaLayanan, double nominalPembayaran, double saldo) {
        this.namaLayanan = namaLayanan;
        this.nominalPembayaran = nominalPembayaran;
        this.saldo = saldo;
    }

    // Implementasi method getBalance
    @Override
    public double getBalance() {
        return this.saldo;
    }

    // Implementasi method getTransactionFee (biaya admin)
    @Override
    public double getTransactionFee() {
        return 2000.0; // Contoh biaya transaksi sesuai soal [cite: 10]
    }

    // Implementasi method processPayment
    @Override
    public void processPayment() {
        // Hitung total biaya (nominal + fee)
        double totalBiaya = this.nominalPembayaran + getTransactionFee();

        System.out.println("Memproses pembayaran sebesar " + (int)this.nominalPembayaran + "..."); // [cite: 29]

        // Cek apakah saldo cukup [cite: 20]
        if (this.saldo >= totalBiaya) {
            this.saldo -= totalBiaya; // Kurangi saldo
            System.out.println("Pembayaran berhasil!"); // [cite: 21]
        } else {
            System.out.println("Pembayaran gagal! Saldo tidak cukup."); // [cite: 22]
        }
    }

    // Implementasi method getPaymentDetails
    @Override
    public String getPaymentDetails() {
        return "Detail Transaksi: Pembayaran dilakukan melalui " + this.namaLayanan; // [cite: 31]
    }
}