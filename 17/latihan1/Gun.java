public class Gun extends Weapon {
    public int bullets;
    
    public Gun(int bullets) {
        this.bullets = bullets;
    }
    
    @Override
    public void attack() {
        if (bullets > 0) {
            System.out.println("Menembak! Peluru tersisa: " + --bullets);
        } else {
            System.out.println("Peluru habis!");
        }
    }
    
    @Override
    public void info() {
        System.out.println("Senjata api dengan peluru: " + bullets);
    }
}