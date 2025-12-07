class Karyawan {
    protected String nama;
    protected double gajiPokok;
    public Karyawan(String nama, double gajiPokok) {
        this.nama = nama;
        this.gajiPokok = gajiPokok;
    }

    public void tampilInfo() {
        System.out.println("Status: Karyawan Biasa");
        System.out.printf("Nama: %s | Gaji Pokok: Rp %.1f%n", nama, gajiPokok);
    }
}
