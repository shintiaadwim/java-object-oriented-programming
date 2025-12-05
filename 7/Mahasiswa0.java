public class Mahasiswa {
    public int nrp;
    public String nama;

    public Mahasiswa(int nrp, String nama) {
        this.nrp = nrp;
        this.nama = nama;
    }

    public void tampilkanData() {
        System.out.println("NRP  : " + nrp);
        System.out.println("Nama : " + nama);
    }
}
