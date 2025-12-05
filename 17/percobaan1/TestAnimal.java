public class TestAnimal {
    public static void main(String args[]){
        Binatang loveBird = new Burung(); // Diubah dari Animal ke Binatang
        Binatang cat = new Mamalia(); // Diubah dari Animal ke Binatang
        Mamalia dolphin = new Mamalia();
        
        loveBird.bernafas();
        loveBird.makan();
        loveBird.berkembangBiak();
        
        cat.bernafas();
        cat.makan();
        cat.berkembangBiak();
        
        dolphin.berkembangBiak();
    }
}