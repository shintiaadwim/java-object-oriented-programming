public class TestAbstract {
    public static void main(String args[]){
        // Weapon weapon = new Knife(); // SALAH: Tidak bisa instantiate abstract class langsung
        Weapon weapon = new Knife(); // BENAR: Polymorphism
        
        Weapon knife = new Knife();
        Weapon gun = new Gun(10); // BENAR: dengan parameter

        knife.attack();
        gun.attack();
        gun.attack();

        Knife knife2 = new Knife();
        Weapon gun2 = new Gun(5); // BENAR: dengan parameter

        knife2.attack();
        gun2.attack();
        gun2.attack();
        
        // Test info method
        System.out.println("\nInfo senjata:");
        knife.info();
        gun.info();
    }
}