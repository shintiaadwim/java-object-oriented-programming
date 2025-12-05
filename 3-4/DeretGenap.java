public class DeretGenap {
    public static void main(String[] args) {
        for (int i = 2; i <= 20; i += 2) {
            if (i % 6 == 0) {
                continue; // lewati bilangan kelipatan 6
            }
            System.out.print(i + " ");
        }
    }
}
