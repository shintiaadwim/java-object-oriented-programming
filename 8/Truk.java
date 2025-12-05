public class Truk {
    private double muatan;
    private double muatanmaks;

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

    public boolean tambahMuatan(double berat) {
        if (muatan + berat <= muatanmaks) {
            muatan += berat;
            return true;
        } else {
            return false;
        }
    }

    public double newtsToKilo(double berat) {
        return berat * 0.10197;
    }

    public double kiloToNewts(double berat) {
        return berat * 9.8;
    }
}
