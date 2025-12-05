class Shape {
    public double length;
    public double width;
    public double height;
    public double volume;

    public Shape(double length, double width, double height) {
        this.length = length;
        this.width = width;
        this.height = height;
        calculateVolume();
    }

    private void calculateVolume() {
        this.volume = length * width * height;
    }

    public double compareTo(Shape shape) {
        return Math.abs(this.volume - shape.volume);
    }

    public void cetak() {
        System.out.println("Panjangxlebarxtinggi = " + (int)length + "x" + (int)width + "x" + (int)height);
        System.out.println("Volume               = " + (int)volume);
    }
}

public class ShapeTester {
    public static void main(String[] args) {
        Shape kubus = new Shape(5, 5, 5);
        Shape balok = new Shape(10, 5, 5);

        kubus.cetak();
        balok.cetak();

        double selisihVolume = kubus.compareTo(balok);
        System.out.println("Selisih Volume       = " + (int)selisihVolume);
    }
}
