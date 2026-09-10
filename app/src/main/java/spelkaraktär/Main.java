package spelkaraktär;

public class Main {
    public static void main(String[] args) {
        Warrior warrior = new Warrior("Conan");
        Mage mage = new Mage("Droggam");

        System.out.println();
        System.out.println("--- Warrior ---");
        warrior.printStatus();

        System.out.println("\n--- Mage ---");
        mage.printStatus();

        System.out.println("\n--- Battle ---");
        mage.throwSpell(warrior);
        warrior.swingsword(mage);

        System.out.println();
        System.out.println("--- Warrior ---");
        warrior.printStatus();

        System.out.println("\n--- Mage ---");
        mage.printStatus();
    }
}
