package spelkaraktär;

public class Mage extends GameCharacter {
    public int mana;
    private String className;

    public Mage(String defaultName) {
        super(defaultName);
        this.className = "Mage";
        this.health = 100;
        this.mana = 100;
    }

    public void throwSpell(GameCharacter target) {
        if (mana >= 20) {
            mana -= 20;
            System.out.println(name + " threw a spell at " + target.name + " and now has " + mana + " mana left");
            target.damage(25); // använder den befintliga damage-metoden i GameCharacter
        } else {
            System.out.println("Not enough mana!");
        }
    }
}