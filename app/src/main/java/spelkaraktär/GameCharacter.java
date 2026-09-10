package spelkaraktär;

public abstract class GameCharacter {
    protected String name;
    protected int health;
    protected int level;

    public GameCharacter(String defaultName) {
        this.name = defaultName;
        this.health = 100;
        this.level = 1;
    }

    public void damage(int amount) {
        health -= amount;

        System.out.println(name + " took " + amount +
                " damage and now has " + health + " health left");

        if (health <= 0) {
            System.out.println(name + " has been defeated!");
        }
    }

    public void healing(int amountHealed) {
        health += amountHealed;

        System.out.println(name + " gained " + amountHealed +
                " health and now has " + health + " health left");

        System.out.println("His level is now " + level);
    }

    abstract public void doDamage(GameCharacter target, int amount);

    public void printStatus() {
        System.out.println("Name: " + name);
        System.out.println("Health: " + health);
        System.out.println("Level: " + level);
    }
}
