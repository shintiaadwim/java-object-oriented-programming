package sekolah;

public class Kelas {
    private int kodekelas;
    private String namakelas;
    private Mahasiswa mahasiswa;

    public Kelas(int kode, String nama) {
        this.kodekelas = kode;
        this.namakelas = nama;
    }

    public void setMhs(Mahasiswa mhs) {
        this.mahasiswa = mhs;
    }

    public void tampilkanInfo() {
        System.out.println("Kode Kelas : " + kodekelas);
        System.out.println("Nama Kelas : " + namakelas);
        if (mahasiswa != null) {
            System.out.println("-- Mahasiswa di kelas ini --");
            mahasiswa.tampilkanInfo();
        } else {
            System.out.println("Belum ada mahasiswa yang terdaftar.");
        }
    }
}
