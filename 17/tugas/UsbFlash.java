public class UsbFlash implements StorageMedia {
    @Override
    public void storeData() {
        System.out.println("USB Flash: Menyimpan data...");
    }
    
    @Override
    public void readData() {
        System.out.println("USB Flash: Membaca data...");
    }
}