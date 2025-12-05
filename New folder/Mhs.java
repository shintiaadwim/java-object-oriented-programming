class Mahasiswa {
    String nama;
    String nrp;
    double ipk;

    public void tampilkanData() {
        System.out.println("Nama : " + nama);
        System.out.println("NRP  : " + nrp);
        System.out.println("IPK  : " + ipk);
    }

    public void updateIPK(double ipkBaru) {
        ipk = ipkBaru;
    }

    public String getPredikat() {
        if (ipk >= 3.5) {
            return "Cumlaude";
        } else if (ipk >= 3.0) {
            return "Sangat Baik";
        } else if (ipk >= 2.5) {
            return "Baik";
        } else {
            return "Cukup";
        }
    }
}

public class Mhs {
    public static void main(String[] args) {
        Mahasiswa mhs1 = new Mahasiswa();

        mhs1.nama = "Shintia Aranzadwi Melati";
        mhs1.nrp = "3124600052";
        mhs1.ipk = 3.5;

        mhs1.tampilkanData();
        System.out.println("Predikat : " + mhs1.getPredikat());

        mhs1.updateIPK(3.8);
        System.out.println("\nSetelah update IPK:");
        mhs1.tampilkanData();
        System.out.println("Predikat : " + mhs1.getPredikat());
    }
}
