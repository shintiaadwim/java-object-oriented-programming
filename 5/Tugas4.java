import java.util.Scanner;

public class Tugas4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan nama pertama: ");
        String nama1 = input.nextLine();
        System.out.print("Masukkan nama kedua: ");
        String nama2 = input.nextLine();

	String[] split1 = nama1.split("\\s+");
	String[] split2 = nama2.split("\\s+");

        if (split1.length < 2 || split2.length < 2) {
            System.out.println("Input harus berupa 'Nama Depan Nama Belakang'.");
            return;
        }

        String first1 = split1[0];
        String last1 = split1[split1.length - 1];

        String first2 = split2[0];
        String last2 = split2[split2.length - 1];

        String namaBaru1 = first1 + " " + last2;
        String namaBaru2 = first2 + " " + last1;

        System.out.println("Nama pertama baru: " + namaBaru1);
        System.out.println("Nama kedua baru  : " + namaBaru2);
    }
}