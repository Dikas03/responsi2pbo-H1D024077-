package pert1;

public class UjiPengguna {
    public static void main(String[] args) {

        Pengguna penggunaTest = new Pengguna(25, 60.0, 170.0);

        penggunaTest.tampilInfo();

        System.out.println("\n--- Demonstrasi Konstanta Final ---");
        System.out.println("Nilai faktor aktivitas: " + Pengguna.FAKTOR_AKTIVITAS);
        System.out.println("Faktor aktivitas bersifat final (konstan).");

        System.out.println("\nJika kita mencoba mengubah nilainya secara langsung (misalnya menjadi 1.5):");

        System.out.println("Kompiler akan menolak dengan error:");
        System.out.println("'cannot assign a value to final variable FAKTOR_AKTIVITAS'");
        System.out.println("---------------------------------------------");
    }
}