public class MainMahasiswa1 {
    public static void main(String[] args) {
        Mahasiswa1 m1 = new Mahasiswa1();
        Mahasiswa1 m2 = new Mahasiswa1("Arul");
        Mahasiswa1 m3 = new Mahasiswa1(312460052, "Mel");

        m1.tampilkanInfo();
        System.out.println("-----------------");
        m2.tampilkanInfo();
        System.out.println("-----------------");
        m3.tampilkanInfo();
    }
}
