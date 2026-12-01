package model;

public class Enemy extends GameEntity {
    private int baseAttackPower;

    public Enemy(String name, int maxHealth, int baseAttackPower) {
        super(name, maxHealth);
        this.baseAttackPower = baseAttackPower;
    }

    @Override
    public void attack(GameEntity target) {
        
        int randomOffset = random.nextInt(8);
        int finalDamage = this.baseAttackPower + randomOffset;
        
        System.out.println("\n👹 " + getName() + " lunges forward to strike back!");
        target.takeDamage(finalDamage);
        System.out.println("❤️ " + target.getName() + " health drops to: " + target.getHealth());
    }
}
