import java.util.Scanner;

public class Faktorial {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan bilangan faktorial: ");
        int n = input.nextInt();

        System.out.printf("%-5s %10s%n", "n", "n!");
        System.out.println("-------------------------");

        long faktorial = 1;
        for (int i = 1; i <= n; i++) {
            faktorial *= i;
            System.out.printf("%-5d %10d%n", i, faktorial);
        }
        System.out.println("-------------------------");
    }
}
