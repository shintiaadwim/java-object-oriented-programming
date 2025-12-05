public class CariAngka {
    public static void main(String[] args) {
        int[][] arrayOfInts = {
            { 32, 87, 3, 589 },
            { 12, 1076, 2000, 8 },
            { 622, 127, 77, 955 }
        };

        int searchFor = 12;
        boolean found = false;

        search:
        for (int i = 0; i < arrayOfInts.length; i++) {
            for (int j = 0; j < arrayOfInts[i].length; j++) {
                if (arrayOfInts[i][j] == searchFor) {
                    System.out.println("Found " + searchFor + " at " + i + ", " + j);
                    found = true;
                    break search;                }
            }
        }

        if (!found) {
            System.out.println(searchFor + " not found in the array.");
        }
    }
}
