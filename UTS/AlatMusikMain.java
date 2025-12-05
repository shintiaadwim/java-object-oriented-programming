// Main Class untuk Tes
public class AlatMusikMain {
    public static void main(String[] args) {
        AlatMusik[] daftarAlat = new AlatMusik[3];
        daftarAlat[0] = new Gitar("Gitar Akustik", "Petik", 6, "Akustik");
        daftarAlat[1] = new Seruling("Seruling Bambu", "Tiup", "Bambu", 30.5);
        daftarAlat[2] = new Gitar("Gitar Listrik", "Petik", 6, "Elektrik");

        for (AlatMusik alat : daftarAlat) {
            alat.tampilkanInfo();
            alat.mainkan();

	    if (alat instanceof Gitar) {
	    	((Gitar) alat).stemGitar();
    	    	((Gitar) alat).petik();
	    } else if (alat instanceof Seruling) {
    	    	((Seruling) alat).aturNada();
    	    	((Seruling) alat).tiup();
	    }
            System.out.println();
        }
    }
}