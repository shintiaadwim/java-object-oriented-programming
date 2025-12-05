public class NilaiMahasiswa {
    public static void main(String[] args) {
        int[][] dataNilai = {
            {1, 81, 90, 62}, // Ahmad
            {2, 50, 83, 87}, // Adang
            {3, 89, 55, 65}, // Dani
            {4, 77, 70, 92}  // Edi
        };

        System.out.println("NRP   Rata-rata");
        System.out.println("---------------------");

        for (int i = 0; i < dataNilai.length; i++) {
            int nrp = dataNilai[i][0];
            double rata = (dataNilai[i][1] + dataNilai[i][2] + dataNilai[i][3]) / 3.0;
            System.out.printf("%-5d %.2f%n", nrp, rata);
        }
        System.out.println("---------------------");
    }
}
