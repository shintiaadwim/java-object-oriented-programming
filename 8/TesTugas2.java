public class TesTugas2 {
    public static void main(String args[]) {
        boolean status;

        Truk truk = new Truk(900);
        System.out.println("Muatan maksimal : " + truk.getMuatanMaks());

        status = truk.tambahMuatan(500.0);
        System.out.println("Tambah muatan : 500 " + (status ? "ok" : "gagal"));

        status = truk.tambahMuatan(300.0);
        System.out.println("Tambah muatan : 300 " + (status ? "ok" : "gagal"));

        status = truk.tambahMuatan(150.0);
        System.out.println("Tambah muatan : 150 " + (status ? "ok" : "gagal"));

        status = truk.tambahMuatan(50.0);
        System.out.println("Tambah muatan : 50 " + (status ? "ok" : "gagal"));

        System.out.println("Muatan sekarang = " + truk.getMuatan());
    }
}
