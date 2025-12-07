package pert1;

class Pengguna {
    private int umur;
    private double beratKg;
    private double tinggiCm;

    public static final double FAKTOR_AKTIVITAS = 1.2;

    public Pengguna(int umur, double beratKg, double tinggiCm) {
        this.umur = umur;
        this.beratKg = beratKg;
        this.tinggiCm = tinggiCm;
    }
        double tinggiMeter = tinggiCm / 100.0;
        return beratKg / (tinggiMeter * tinggiMeter);
    }
    void tampilKategori() {
        double bmi = hitungBMI();

        System.out.print("Kategori BMI      : ");
        if (bmi < 18.5) {
            System.out.println("Kurus");
        } else if (bmi < 25) {
            System.out.println("Normal");
        } else { // BMI >= 25
            System.out.println("Obesitas");
        }
    }
    double hitungKalori() {
        return beratKg * FAKTOR_AKTIVITAS * 10;
    }

    void tampilInfo() {
        System.out.println("=== Informasi Kesehatan Pengguna ===");
        System.out.println("Umur              : " + umur + " tahun");
        System.out.println("Berat badan       : " + beratKg + " kg");
        System.out.println("Tinggi badan      : " + tinggiCm + " cm");
        System.out.printf("BMI               : %.2f%n", hitungBMI());
        tampilKategori();
        System.out.printf("Kebutuhan Kalori  : %.0f kal/hari%n", hitungKalori());
        System.out.println("====================================");
    }
}
