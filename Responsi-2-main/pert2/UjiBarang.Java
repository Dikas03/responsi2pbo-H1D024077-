package pert2;

public class UjiBarang {
    public static void main(String[] args) {

        System.out.println("=== INVENTARIS TOKO NADAKITA ===");

        BarangMusik gitarAkustik = new BarangMusik("GTR-001", "Gitar Akustik Yamaha");

        gitarAkustik.ubahHarga(1500000.00);

        gitarAkustik.tambahStok(5);

        BarangMusik drumSet = new BarangMusik("DRM-001", "Drum Set Pearl", 8500000.00, 3);

        gitarAkustik.tampilInfo();
        drumSet.tampilInfo();
    }
}
