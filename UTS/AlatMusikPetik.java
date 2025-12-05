// Subclass alat musik petik
class AlatMusikPetik extends AlatMusik {
    private int jumlahSenar;

    public AlatMusikPetik(String nama, String jenis, int jumlahSenar) {
        super(nama, jenis);
        this.jumlahSenar = jumlahSenar;
    }

    public void petik() {
        System.out.println(getNama() + " dipetik dengan " + jumlahSenar + " senar");
    }

    @Override
    public void mainkan() {
        System.out.println(getNama() + " dimainkan dengan cara dipetik");
    }
}