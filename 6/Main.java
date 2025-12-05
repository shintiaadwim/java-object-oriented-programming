import java.util.ArrayList;

class Mahasiswa {
    String nama;
    String nrp;
    
    public Mahasiswa(String nama, String nrp) {
        this.nama = nama;
        this.nrp = nrp;
    }

    public void tampilkanInfo() {
        System.out.println("Nama: " + nama);
        System.out.println("NRP : " + nrp);
        System.out.println();
    }

    public String getNama() {
        return nama;
    }
}

class MataKuliah {
    private String kode;
    private String namaMatkul;
    private int sks;

    public MataKuliah(String kode, String namaMatkul, int sks) {
        this.kode = kode;
        this.namaMatkul = namaMatkul;
        this.sks = sks;
    }

    public void tampilkanMatkul() {
        System.out.printf("%-10s %-20s %-5d\n", kode, namaMatkul, sks);
    }

    public int getSks() {
        return sks;
    }

    public void setSks(int sksBaru) {
        this.sks = sksBaru;
    }
}

class KRS {
    private Mahasiswa mhs;
    private ArrayList<MataKuliah> daftarMatkul = new ArrayList<>();

    public KRS(Mahasiswa mhs) {
        this.mhs = mhs;
    }

    public void tambahMatkul(MataKuliah mk) {
        daftarMatkul.add(mk);
    }

    public void tampilkanKRS() {
        System.out.printf("%-10s %-20s %-5s\n", "Kode", "Nama Matkul", "SKS");
        System.out.println("----------------------------------------");
        
        for (MataKuliah mk : daftarMatkul) {
            mk.tampilkanMatkul();
        }
        
        System.out.println("----------------------------------------");
        System.out.printf("%-31s %-5d\n", "Total SKS:", hitungTotalSKS());
    }

    public int hitungTotalSKS() {
        int total = 0;
        for (MataKuliah mk : daftarMatkul) {
            total += mk.getSks();
        }
        return total;
    }

    public String getNamaMahasiswa() {
        return mhs.getNama();
    }

    public boolean cekSKSMaksimum(int batas) {
        return hitungTotalSKS() <= batas;
    }
}

public class Main {
    public static void main(String[] args) {
        Mahasiswa mhs1 = new Mahasiswa("Shintia Aranzadwi", "3124600052");
        
        MataKuliah mk1 = new MataKuliah("IF101", "Algoritma", 3);
        MataKuliah mk2 = new MataKuliah("IF102", "Struktur Data", 4);
        MataKuliah mk3 = new MataKuliah("IF103", "Basis Data", 3);

        KRS krs = new KRS(mhs1);
        krs.tambahMatkul(mk1);
        krs.tambahMatkul(mk2);
        krs.tambahMatkul(mk3);

        mhs1.tampilkanInfo();
        krs.tampilkanKRS();
    }
}