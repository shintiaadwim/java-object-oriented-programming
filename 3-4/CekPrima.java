import java.util.Scanner;

public class CekPrima {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan bilangan? ");
        int n = input.nextInt();

        boolean isPrima = true;

        if (n <= 1) {
            isPrima = false;
        } else {
            for (int i = 2; i <= Math.sqrt(n); i++) {
                if (n % i == 0) {
                    isPrima = false;
                    break;
                }
            }
        }

        if (isPrima) {
            System.out.println(n + " adalah bilangan prima");
        } else {
            System.out.println(n + " bukan termasuk bilangan prima");
        }

        input.close();
    }
}
