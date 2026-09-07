package spelkaraktär;

public class Mage extends GameCharacter {
    private String className;
    public int mana;

    public Mage(String defaultName) {
        super(defaultName);
        this.className = "Mage";
        this.health = 100;
        this.mana = 60;
    }
}
