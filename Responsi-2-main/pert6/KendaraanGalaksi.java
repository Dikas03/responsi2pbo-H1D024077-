public abstract class KendaraanGalaksi {
    protected String nama;
    protected int energi; // Persentase 0-100
    protected int kapasitasPenumpang;

    public KendaraanGalaksi(String nama, int kapasitasPenumpang) {
        this.nama = nama;
        this.kapasitasPenumpang = kapasitasPenumpang;
        this.energi = 100; // Energi awal selalu penuh (100%)
    }

    // Method umum (Concrete)
    public void tampilkanStatus() {
        System.out.println(nama + " | Energi: " + energi + "% | Kapasitas: " + kapasitasPenumpang + " orang");
    }

    // Method Abstrak (Wajib di-override oleh subclass)
    public abstract void aktifkanMesin();
    public abstract void jelajah(int jarak);
    public abstract void isiEnergi();
}