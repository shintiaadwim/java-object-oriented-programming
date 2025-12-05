public class Mahasiswa extends User {
    private Dosen dosenWali;
    private String kelas;

    public Mahasiswa() {}

    public Mahasiswa(String username, String password) {
        super(username, password);
    }

    public Mahasiswa(String username, String password, String phone, String kelas, Dosen dosenWali) {
        super(null, phone, username, password);
        this.kelas = kelas;
        this.dosenWali = dosenWali;
    }
}