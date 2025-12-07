public class UjiGalaksi {
    public static void main(String[] args) {
        System.out.println("=== UJI SISTEM KENDARAAN GALAKSI ===\n");

        // --- SKENARIO 1: PESAWAT TEMPUR ---
        System.out.println("--- PESAWAT TEMPUR ---");
        PesawatTempur astra = new PesawatTempur("Astra-Fury", 2, 8);
        
        astra.aktifkanMesin();
        astra.jelajah(10); // Butuh 30% energi (10 * 3)
        astra.jelajah(30); // Butuh 90% energi (30 * 3) -> Harusnya Gagal karena sisa energi 70%
        astra.tembakRudal(3);
        astra.tampilkanStatus();

        System.out.println(); // Spasi pemisah

        // --- SKENARIO 2: KAPAL EKSPLORASI ---
        System.out.println("--- KAPAL EKSPLORASI ---");
        KapalEksplorasi voyager = new KapalEksplorasi("Voyager X", 10, 4);
        
        voyager.aktifkanMesin();
        voyager.jelajah(15); // Butuh 30% energi (15 * 2)
        voyager.scanPlanet("Kepler-442b");
        voyager.tampilkanStatus();
    }
}