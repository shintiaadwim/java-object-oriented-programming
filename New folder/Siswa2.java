class Siswa {
    public int nrp;

    public Siswa(int i) {
	nrp=i;
    }

    public void setNrp(int i) {
	nrp=i;
    }

    public int getNrp() {
	return nrp;
    }
}

public class Siswa2 {
    public static void main(String[] args) {

        Siswa anak1 = new Siswa(3124652);
	Siswa anak2 = new Siswa(0);
        anak2.setNrp(12345);

        System.out.println("NRP awal    : " + anak1.getNrp());
	System.out.println("NRP setelah : " + anak2.getNrp());
    }
}
