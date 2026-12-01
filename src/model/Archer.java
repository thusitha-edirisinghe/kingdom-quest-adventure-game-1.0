package model;

public class Archer extends PlayerCharacter {
    public Archer(String name) {
        super(name, 120);
        getInventory()[0] = new Weapon("Recurve Bow", 14);
        getInventory()[1] = new Weapon("Poison Dagger", 9);
        equipWeapon(0);
    }

    @Override
    public void attack(GameEntity target) {
        Weapon weapon = getEquippedWeapon();
        int base = weapon.getBaseDamage();
        int randomOffset = random.nextInt(6); 
        int finalDamage = base + randomOffset;
        
        System.out.println("\n🎯 " + getName() + " strikes using their " + weapon.getWeaponName() + "!");
        target.takeDamage(finalDamage);
        System.out.println("💥 " + target.getName() + " health drops to: " + target.getHealth());
    }
}