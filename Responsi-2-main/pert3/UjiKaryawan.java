public class UjiKaryawan {
    public static void main(String[] args) {

        System.out.println("=== DATA KARYAWAN TECHMAJU ===");
        
        Karyawan budi = new Karyawan("Budi Santoso", 4000000.0);
        budi.tampilInfo();

        System.out.println(); // Baris kosong untuk pemisah
        
        Manajer siti = new Manajer("Siti Aminah", 6000000.0, 2500000.0);
        siti.tampilInfo();

    }
}
