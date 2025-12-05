class Manajer extends Pegawai {
    int tunjangan;

    Manajer(String nama, int gaji, int tunjangan) {
        super(nama, gaji);
        this.tunjangan = tunjangan;
    }

    @Override
    void tampilkanInfo() {
        System.out.println("=== Data Manajer ===");
        System.out.println("Nama: " + nama);
        System.out.println("Gaji: " + gaji);
        System.out.println("Tunjangan: " + tunjangan);
    }
}
