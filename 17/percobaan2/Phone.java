public class Phone {
    public String phoneNumber;
    
    public Phone(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
    
    public void call() {
        System.out.println("Memanggil nomor...");
    }
    
    public void receiveCall() {
        System.out.println("Menerima panggilan...");
    }
}