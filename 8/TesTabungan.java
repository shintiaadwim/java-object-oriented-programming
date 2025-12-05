public class TesTabungan {
    public static void main(String[] args) {
        MultiTabungan tabungan = new MultiTabungan(100000);
        System.out.println("Saldo awal (IDR): " + tabungan.getSaldo());

        tabungan.simpanUang(10, "USD");
        System.out.println("Setelah simpan 10 USD, saldo: " + tabungan.getSaldo());

        tabungan.simpanUang(5, "AUD");
        System.out.println("Setelah simpan 5 AUD, saldo: " + tabungan.getSaldo());

        boolean status = tabungan.ambilUang(50, "USD");
        System.out.println("Ambil 50 USD: " + (status ? "Berhasil" : "Gagal"));
        System.out.println("Saldo sekarang: " + tabungan.getSaldo());

        status = tabungan.ambilUang(20, "AUD");
        System.out.println("Ambil 20 AUD: " + (status ? "Berhasil" : "Gagal"));
        System.out.println("Saldo sekarang: " + tabungan.getSaldo());

        status = tabungan.ambilUang(2000000, "IDR");
        System.out.println("Ambil 2.000.000 IDR: " + (status ? "Berhasil" : "Gagal"));
        System.out.println("Saldo akhir: " + tabungan.getSaldo());
    }
}
