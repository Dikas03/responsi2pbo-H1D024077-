public class PesawatTempur extends KendaraanGalaksi {
    private int jumlahRudal;

    public PesawatTempur(String nama, int kapasitasPenumpang, int jumlahRudal) {
        super(nama, kapasitasPenumpang);
        this.jumlahRudal = jumlahRudal;
    }

    @Override
    public void aktifkanMesin() {
        if (energi < 20) {
            System.out.println("Gagal! Energi di bawah 20%.");
        } else {
            System.out.println("Mesin pesawat tempur diaktifkan.");
        }
    }

    @Override
    public void jelajah(int jarak) {
        int kebutuhanEnergi = jarak * 3; // Konsumsi 3% per km
        if (energi >= kebutuhanEnergi) {
            energi -= kebutuhanEnergi;
            System.out.println("Pesawat tempur menjelajah sejauh " + jarak + " km.");
        } else {
            System.out.println("Energi tidak mencukupi untuk menjelajah sejauh " + jarak + " km.");
        }
    }

    @Override
    public void isiEnergi() {
        this.energi = 100;
        System.out.println("Energi diisi ulang hingga penuh.");
    }

    // Method Unik Pesawat Tempur
    public void tembakRudal(int jumlah) {
        if (jumlahRudal >= jumlah) {
            jumlahRudal -= jumlah;
            System.out.println("Menembakkan " + jumlah + " rudal!");
        } else {
            System.out.println("Rudal tidak cukup!");
        }
    }
}