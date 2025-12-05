public class Ballpoint implements StorageMedia, LaserPointer {
    public void draw() {
        System.out.println("Ballpoint: Menggambar...");
    }
    
    @Override
    public void pointLaser() {
        System.out.println("Ballpoint: Menunjuk dengan laser pointer...");
    }
    
    @Override
    public void storeData() {
        System.out.println("Ballpoint: Menyimpan data di memory internal...");
    }
    
    @Override
    public void readData() {
        System.out.println("Ballpoint: Membaca data dari memory internal...");
    }
}