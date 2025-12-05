public class Tugas2 {
    public static void main(String[] args) {
        String teks = "Selamat Datang di PENS";

        String kapital = teks.toUpperCase();
        System.out.println("Huruf kapital : " + kapital);
        
        String kecil = teks.toLowerCase();
        System.out.println("Huruf kecil   : " + kecil);
        
        int panjang = teks.length();
        System.out.println("Panjang string: " + panjang);
        
        int indexPENS = teks.indexOf("PENS");
        System.out.println("Kata 'PENS' terdapat pada indeks ke: " + indexPENS);
    }
}