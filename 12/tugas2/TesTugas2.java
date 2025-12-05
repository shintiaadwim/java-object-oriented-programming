public class TesTugas2 {
    public static void main(String[] args) {
        Katak o1 = new Katak(5, "Froggy");
        Kecebong o2 = new Kecebong(2, "Junior Frog", 10);

        System.out.println("=== Obyek 1 ===");
        System.out.println("Nama: " + o1.getNama());
        System.out.println("Umur: " + o1.getUmur());
        System.out.println("Cara bergerak: " + o1.caraBergerak());

        System.out.println("\n=== Obyek 2 ===");
        System.out.println("Nama: " + o2.getNama());
        System.out.println("Umur: " + o2.getUmur());
        System.out.println("Panjang ekor: " + o2.getPanjangEkor());
        System.out.println("Cara bergerak: " + o2.caraBergerak());
    }
}
