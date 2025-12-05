package perbankan;

public class PengambilanUang extends Tabungan {
    private int proteksi;

    public PengambilanUang(int saldo, int proteksi) {
        super(saldo);
        this.proteksi = proteksi;
    }

    public PengambilanUang(int saldo, double tingkatBunga, int proteksi) {
        super(saldo);
        this.proteksi = proteksi;
    }

//    @Override
    public boolean ambilUang(int jumlah) {
        if ((saldo - jumlah) >= proteksi) {
            saldo -= jumlah;
            return true;
        } else {
            return false;
        }
    }
}
