public class MultiTabungan {
    private int saldo;

    public MultiTabungan(int initsaldo) {
        this.saldo = initsaldo;
    }

    public int getSaldo() {
        return saldo;
    }

    private int convertToIDR(int jumlah, String currency) {
        switch (currency.toUpperCase()) {
            case "USD":
                return jumlah * 9000;
            case "AUD":
                return jumlah * 10000;
            case "IDR":
                return jumlah;
            default:
                throw new IllegalArgumentException("Mata uang tidak dikenal: " + currency);
        }
    }

    public void simpanUang(int jumlah, String currency) {
        int dalamIDR = convertToIDR(jumlah, currency);
        saldo += dalamIDR;
    }

    public boolean ambilUang(int jumlah, String currency) {
        int dalamIDR = convertToIDR(jumlah, currency);
        if (saldo >= dalamIDR) {
            saldo -= dalamIDR;
            return true;
        } else {
            return false;
        }
    }
}
