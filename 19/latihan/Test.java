public class Test {
    public static void main(String[] args) {
        Car car = new Car();
        
        car.startCar();
        
        Audio audioSystem = new Audio();
        car.installAudio(audioSystem);
        
        UsbFlash usb = new UsbFlash();
        car.playMusic(usb);
        
        Wheel newWheel = new Wheel(2);
        car.replaceWheel(2, newWheel);
    }
}