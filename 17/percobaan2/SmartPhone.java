public class SmartPhone extends Phone implements Camera, CardReader {
    public String lens;
    
    public SmartPhone(String phoneNumber, String lens) {
        super(phoneNumber);
        this.lens = lens;
    }
    
    @Override
    public void captureImage() {
        System.out.println("Mengambil gambar dengan lensa: " + lens);
    }
    
    @Override
    public void readCard() {
        System.out.println("Membaca kartu memori...");
    }
    
    // Method tambahan untuk demonstrasi
    public void showInfo() {
        System.out.println("Nomor HP: " + phoneNumber);
        System.out.println("Tipe Lensa: " + lens);
    }
}