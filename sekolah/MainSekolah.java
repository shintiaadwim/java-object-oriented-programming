package sekolah;

public class MainSekolah {
    public static void main(String[] args) {
        Mahasiswa m1 = new Mahasiswa(3124652, "Mel");
        Kelas k1 = new Kelas(101, "Pemrograman Java");

        k1.setMhs(m1);
        k1.tampilkanInfo();
    }
}
