class Dosen extends Orang {
    int nip;

    Dosen(String nama) {
        super(nama);
    }

    Dosen(String nama, int nip) {
        super(nama);
        this.nip = nip;
    }

    Dosen(String nama, int nip, int umur) {
        super(nama, umur);
        this.nip = nip;
    }

    void Info() {
        System.out.println("Nama : " + nama);
        System.out.println("NIP  : " + nip);
        System.out.println("Umur : " + umur);
    }
}