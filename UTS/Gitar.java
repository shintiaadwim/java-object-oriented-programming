// Gitar
class Gitar extends AlatMusikPetik {
    private String jenisGitar;

    public Gitar(String nama, String jenis, int jumlahSenar, String jenisGitar) {
        super(nama, jenis, jumlahSenar);
        this.jenisGitar = jenisGitar;
    }

    public void stemGitar() {
        System.out.println(getNama() + " sedang disetem");
    }
}