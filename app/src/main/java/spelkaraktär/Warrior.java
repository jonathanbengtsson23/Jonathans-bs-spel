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

    public void throwSpell(GameCharacter target) {
        if (mana >= 20) {
            mana -= 20;
            target.damage(25); // använder den befintliga damage-metoden i GameCharacter
            System.out.println(name + " threw a spell and now has " + mana + " mana left");
        } else {
            System.out.println("Not enough mana!");
        }
    }
}