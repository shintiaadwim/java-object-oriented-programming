import java.util.Scanner;

public class TukarHuruf {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan string: ");
        String input = sc.nextLine();

        if (input.length() < 2) {
            System.out.println("String harus memiliki minimal 2 huruf!");
            return;
        }

        char first = input.charAt(0);
        char last = input.charAt(input.length() - 1);
        char firstLower = Character.toLowerCase(first);
        char lastLower = Character.toLowerCase(last);

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);

            if (Character.toLowerCase(c) == firstLower) {
                if (Character.isUpperCase(c)) {
                    result.append(Character.toUpperCase(last));
                } else {
                    result.append(Character.toLowerCase(last));
                }
            } else if (Character.toLowerCase(c) == lastLower) {
                if (Character.isUpperCase(c)) {
                    result.append(Character.toUpperCase(first));
                } else {
                    result.append(Character.toLowerCase(first));
                }
            } else {
                result.append(c);
            }
        }
        System.out.println("Hasil: " + result.toString());
    }
}
