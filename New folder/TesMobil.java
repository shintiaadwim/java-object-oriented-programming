class Mobil {
    String nama;
    String warna;
    String jenis;
    int kapasitas;
    int jumlah;

    public Mobil(String nama, String warna, String jenis, int kapasitas, int jumlah) {
        this.nama = nama;
        this.warna = warna;
        this.jenis = jenis;
        this.kapasitas = kapasitas;
        this.jumlah = jumlah;
    }

    public void infoMobil() {
        System.out.println("Nama       : " + nama);
        System.out.println("Warna      : " + warna);
        System.out.println("Jenis      : " + jenis);
        System.out.println("Kapasitas  : " + kapasitas);
        System.out.println("Jumlah     : " + jumlah);
        System.out.println("----------------------------");
    }
}

public class TesMobil {
 public static void main(String[] args) {
        Mobil mobil1 = new Mobil("Toyota", "Biru", "Minibus", 2000, 2);
        Mobil mobil2 = new Mobil("Daihatsu", "Hitam", "Pick up", 1500, 2);
        Mobil mobil3 = new Mobil("Suzuki", "Silver", "SUV", 1800, 5);
        Mobil mobil4 = new Mobil("Honda", "Merah", "Sedan", 1500, 3);

        System.out.println("=== Data Mobil Rental ===");
        mobil1.infoMobil();
        mobil2.infoMobil();
        mobil3.infoMobil();
        mobil4.infoMobil();
 }
}

