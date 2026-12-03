class Character {

    private int health;
    private final int maxHealth;

    // Constructor
    Character(int maxHealth) {
        this.maxHealth = maxHealth;
        this.health = maxHealth;
    }

    // Method to reduce health
    public void takeDamage(int amount) {
        health = health - amount;

        if (health < 0) {
            health = 0;
        }

        System.out.println("Health after damage: " + health);
    }

    // Method to increase health
    public void heal(int amount) {
        health = health + amount;

        if (health > maxHealth) {
            health = maxHealth;
        }

        System.out.println("Health after healing: " + health);
    }

    // Getter method (read-only access)
    public int getHealth() {
        return health;
    }
}

public class WEEK7_Q6 {

    public static void main(String[] args) {

        Character c = new Character(100);

        c.takeDamage(30);

        c.heal(50);

        c.takeDamage(150);

        System.out.println("Final Health: " + c.getHealth());
    }
}