package sekolah;

public class Mahasiswa {
    private int nrp;
    private String nama;

    public Mahasiswa(int nrp, String nama) {
        this.nrp = nrp;
        this.nama = nama;
    }

    public void tampilkanInfo() {
        System.out.println("NRP  : " + nrp);
        System.out.println("Nama : " + nama);
    }
}
