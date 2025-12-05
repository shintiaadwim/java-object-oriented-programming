class Truk {
    double muatan;
    double muatanmaks;

    public Truk(double beratmaks) {
        this.muatanmaks = beratmaks;
        this.muatan = 0;  
    }

    public double getMuatan() {
	return muatan;
    }

    public double getMuatanMaks() {
	return muatanmaks;
    }

    public void tambahMuatan(double berat) {
        if (muatan + berat <= muatanmaks) {
            muatan += berat;
        }
    }

}

public class TesLatihan3 {
    public static void main(String args[]) {
	Truk truk = new Truk(1000);
	System.out.println("Muatan maksimal = " + truk.getMuatanMaks());
	truk.tambahMuatan(500.0);
	System.out.println("Tambah muatan : 500 ");
	truk.tambahMuatan(350.0);
	System.out.println("Tambah muatan : 350 ");
	truk.tambahMuatan(100.0);
	System.out.println("Tambah muatan : 100 ");
	truk.tambahMuatan(150.0);
	System.out.println("Tambah muatan : 150 ");
	System.out.println("Muatan sekarang = " + truk.getMuatan());
    }
}