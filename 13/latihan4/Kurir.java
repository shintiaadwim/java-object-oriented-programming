class Kurir extends Pegawai {
    int bonus;

    Kurir(String nama, int gaji, int bonus) {
        super(nama, gaji);
        this.bonus = bonus;
    }

    @Override
    void tampilkanInfo() {
        System.out.println("=== Data Kurir ===");
        System.out.println("Nama: " + nama);
        System.out.println("Gaji: " + gaji);
        System.out.println("Bonus: " + bonus);
    }
}
