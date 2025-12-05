public class Main {
    static void cetakInfoPegawai(Pegawai p) {
        p.tampilkanInfo();
        System.out.println();
    }

    public static void main(String[] args) {
        Pegawai p1 = new Manajer("Andi", 8000000, 2000000);
        Pegawai p2 = new Kurir("Budi", 4000000, 500000);

        cetakInfoPegawai(p1);
        cetakInfoPegawai(p2);
    }
}
