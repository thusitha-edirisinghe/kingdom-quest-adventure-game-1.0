package model;

import java.util.Random;

public abstract class GameEntity implements Combatable {

    private String name;
    private int health;
    private int maxHealth;

    protected Random random = new Random();

    public GameEntity(String name, int maxHealth) {
        this.name = name;
        this.maxHealth = maxHealth;
        this.health = maxHealth;
    }

    public GameEntity(String name) {
        this(name, 100);
    }

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public int getMaxHealth() {
        return maxHealth;
    }

    public boolean isAlive() {
        return this.health > 0;
    }

    public void restoreFullHealth() {
        this.health = this.maxHealth;
    }

    public void takeDamage(int damage) {
        this.health -= damage;
        if (this.health < 0) {
            this.health = 0;
        }
    }
}
