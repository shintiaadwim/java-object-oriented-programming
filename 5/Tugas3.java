import java.util.Scanner;

public class Tugas3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan string: ");
        String teks = input.nextLine();

        // Pisahkan berdasarkan spasi (per kata)
        String[] kata = teks.split(" ");
        StringBuilder hasil = new StringBuilder();

        for (String k : kata) {
            if (k.length() > 1) {
                char hurufAwal = k.charAt(0);
                char hurufAkhir = k.charAt(k.length() - 1);

                // Tukar huruf pertama & terakhir
                String tengah = k.substring(1, k.length() - 1);
                String baru = hurufAkhir + tengah + hurufAwal;

                // Normalisasi: huruf pertama kapital, sisanya kecil
                baru = baru.substring(0,1).toUpperCase() + baru.substring(1).toLowerCase();

                hasil.append(baru).append(" ");
            } else {
                hasil.append(k.toLowerCase()).append(" "); // jika kata hanya 1 huruf
            }
        }

        System.out.println("String hasil: " + hasil.toString().trim());
    }
}
