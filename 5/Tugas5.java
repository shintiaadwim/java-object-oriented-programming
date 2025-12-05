import java.util.Scanner;

public class Tugas5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan kalimat utama: ");
        String kalimat = input.nextLine();

        System.out.print("Masukkan kata yang diganti: ");
        String target = input.nextLine();

        System.out.print("Masukkan kata pengganti: ");
        String pengganti = input.nextLine();

        String kalimatBaru = kalimat.replace(target, pengganti);

        System.out.println("Kalimat utama menjadi: " + kalimatBaru);
    }
}
