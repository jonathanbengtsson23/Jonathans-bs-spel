package spelkaraktär;

public class Main {
    public static void main(String[] args) {
        Warrior warrior = new Warrior("Conan");
        warrior.damageShield(50);
        warrior.printStatus();
    }
}
