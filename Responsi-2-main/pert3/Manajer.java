class Manajer extends Karyawan {
    private double tunjangan;
    
    public Manajer(String nama, double gajiPokok, double tunjangan) {
        super(nama, gajiPokok);
        this.tunjangan = tunjangan;
    }
    
    public double hitungTotalGaji() {
        return gajiPokok + tunjangan;
    }
    
    @Override
    public void tampilInfo() {

        System.out.println("Status: Manajer");
        
        System.out.printf("Nama: %s | Gaji Pokok: Rp %.1f | Tunjangan: Rp %.1f%n",
                super.nama, gajiPokok, tunjangan);

        System.out.printf("Total Pendapatan: Rp %.1f%n", hitungTotalGaji());
    }
}
