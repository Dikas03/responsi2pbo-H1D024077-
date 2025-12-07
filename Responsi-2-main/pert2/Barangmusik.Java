package pert2;

class BarangMusik {
    
    private String kode;
    private String nama;
    private double harga;
    private int stok;

    public BarangMusik(String kode, String nama) {
        this(kode, nama, 0.0, 0);
    }

    public BarangMusik(String kode, String nama, double harga) {
        this(kode, nama, harga, 0);
    }

    public BarangMusik(String kode, String nama, double harga, int stok) {
        this.kode = kode;
        this.nama = nama;
        this.harga = harga;
        this.stok = stok;
    }

    void ubahHarga(double hargaBaru) {
        if (hargaBaru > 0) {
            this.harga = hargaBaru;
        }
    }

    void tambahStok(int jumlah) {
        if (jumlah > 0) {
            this.stok += jumlah;
        }
    }

    void tampilInfo() {
        System.out.printf("Alat musik %s | Kode: %s | Harga: Rp %.1f | Stok: %d unit%n",
                nama, kode, harga, stok);
    }
}
