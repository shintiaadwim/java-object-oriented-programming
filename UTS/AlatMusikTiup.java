// Subclass alat musik tiup
class AlatMusikTiup extends AlatMusik {
    private String bahan;

    public AlatMusikTiup(String nama, String jenis, String bahan) {
        super(nama, jenis);
        this.bahan = bahan;
    }

    public void tiup() {
        System.out.println(getNama() + " ditiup, terbuat dari " + bahan);
    }

    @Override
    public void mainkan() {
        System.out.println(getNama() + " dimainkan dengan cara ditiup");
    }
}