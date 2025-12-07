class KapalEksplorasi extends KendaraanGalaksi {
    private int levelModulScan;

    public KapalEksplorasi(String nama, int kapasitasPenumpang, int levelModulScan) {
        super(nama, kapasitasPenumpang);
        this.levelModulScan = levelModulScan;
    }

    @Override
    public void aktifkanMesin() {
        if (energi < 15) {
            System.out.println("Energi kritis! Kapal eksplorasi tidak bisa berangkat.");
        } else {
            System.out.println("Kapal eksplorasi siap berangkat!");
        }
    }

    @Override
    public void jelajah(int jarak) {
        int kebutuhanEnergi = jarak * 2; // Konsumsi 2% per km (Lebih efisien)
        if (energi >= kebutuhanEnergi) {
            energi -= kebutuhanEnergi;
            System.out.println("Kapal eksplorasi menjelajah sejauh " + jarak + " km.");
        } else {
            System.out.println("Energi tidak mencukupi untuk perjalanan " + jarak + " km.");
        }
    }

    @Override
    public void isiEnergi() {
        this.energi = 100;
        System.out.println("Energi kapal eksplorasi diisi penuh.");
    }

    // Method Unik Kapal Eksplorasi
    public void scanPlanet(String namaPlanet) {
        System.out.println("Melakukan scan pada planet " + namaPlanet + " dengan modul level " + levelModulScan + ".");
    }
}