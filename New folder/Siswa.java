public class Siswa {
    int nrp;
    String nama;
    
    public void setNrp(int i) {
	nrp=i;
    }

    public void setNama(String i) {
	nama=i;
    }

    public static void main(String[] args) {

        Siswa anak = new Siswa();
        anak.setNrp(3124652);
        anak.setNama("Shintia");

        System.out.println("NRP  : " + anak.nrp);
        System.out.println("Nama : " + anak.nama);
    }

}