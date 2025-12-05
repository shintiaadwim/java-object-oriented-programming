public class Wheel {
    private int position;
    
    public Wheel() {}
    
    public Wheel(int position) {
        this.position = position;
    }
    
    public void rotate() {
        System.out.println("Wheel at position " + position + " is rotating");
    }
}