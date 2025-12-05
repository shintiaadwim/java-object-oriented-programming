public class Car {
    public Engine engine;          // Composition
    public Wheel[] wheels;         // Aggregation
    public Audio audio;            // Association

    public Car() {
        this.engine = new Engine();  // Composition
        
        // Aggregation - Wheel bisa hidup tanpa Car
        this.wheels = new Wheel[4];
        for (int i = 0; i < 4; i++) {
            this.wheels[i] = new Wheel(i + 1);
        }
    }

    public void replaceWheel(int position, Wheel newWheel) {
        if (position >= 1 && position <= 4) {
            this.wheels[position - 1] = newWheel;  // Aggregation
            System.out.println("Wheel at position " + position + " replaced");
        }
    }

    public void installAudio(Audio audio) {
        this.audio = audio;        // Association
        System.out.println("Audio system installed");
    }

    public void playMusic(UsbFlash usb) {  // Dependency
        usb.readData();
        if (this.audio != null) {
            this.audio.playMusic();
        }
    }
    
    public void startCar() {
        engine.start();
        for (Wheel wheel : wheels) {
            wheel.rotate();
        }
    }
}