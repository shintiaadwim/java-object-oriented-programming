public class Main {
    public static void main(String[] args) {
        // Membuat objek-objek
        Ballpoint ballpoint = new Ballpoint();
        Gun gun = new Gun();
        UsbFlash usbFlash = new UsbFlash();
        
        System.out.println("=== BALLPOINT ===");
        ballpoint.draw();
        ballpoint.pointLaser();
        ballpoint.storeData();
        ballpoint.readData();
        
        System.out.println("\n=== GUN ===");
        gun.pointLaser();
        
        System.out.println("\n=== USB FLASH ===");
        usbFlash.storeData();
        usbFlash.readData();
        
        System.out.println("\n=== DEMONSTRASI POLIMORFISME ===");
        
        // Menggunakan interface sebagai tipe referensi
        StorageMedia storage1 = ballpoint;
        StorageMedia storage2 = usbFlash;
        
        LaserPointer pointer1 = ballpoint;
        LaserPointer pointer2 = gun;
        
        System.out.println("\n-- Storage Media --");
        storage1.storeData();
        storage2.readData();
        
        System.out.println("\n-- Laser Pointer --");
        pointer1.pointLaser();
        pointer2.pointLaser();
    }
}