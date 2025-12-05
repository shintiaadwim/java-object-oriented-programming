public class TestPhone {
    public static void main(String[] args) {
        SmartPhone myPhone = new SmartPhone("08123456789", "48MP");
        
        myPhone.showInfo();
        System.out.println();
        
        // Method dari Phone
        myPhone.call();
        myPhone.receiveCall();
        
        // Method dari Camera interface
        myPhone.captureImage();
        
        // Method dari CardReader interface
        myPhone.readCard();
    }
}