import java.util.Scanner;

public class Tugas1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan kalimat: ");
        String kalimat = input.nextLine();

        System.out.print("Masukkan karakter yang ingin dicari: ");
        char karakter = input.next().charAt(0);

        System.out.print("Karakter '" + karakter + "' terdapat pada indeks ke: ");
        boolean ditemukan = false;
        for (int i = 0; i < kalimat.length(); i++) {
            if (kalimat.charAt(i) == karakter) {
                System.out.print(i + "  ");
                ditemukan = true;
            }
        }

        if (!ditemukan) {
            System.out.print("tidak ditemukan.");
        }
    }
}
