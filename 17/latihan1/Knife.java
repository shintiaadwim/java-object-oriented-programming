public class Knife extends Weapon {
    public String knifeEdge;
    
    public Knife() {
        this.knifeEdge = "Sharp";
    }
    
    @Override
    public void attack() {
        System.out.println("Menusuk dengan pisau bermata: " + knifeEdge);
    }
    
    @Override
    public void info() {
        System.out.println("Pisau dengan mata: " + knifeEdge);
    }
}