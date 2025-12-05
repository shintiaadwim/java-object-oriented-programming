// Seruling
class Seruling extends AlatMusikTiup {
    private double panjang;

    public Seruling(String nama, String jenis, String bahan, double panjang) {
        super(nama, jenis, bahan);
        this.panjang = panjang;
    }

    public void aturNada() {
        System.out.println(getNama() + " diatur nadanya dan panjang: " + panjang + " cm");
    }
}