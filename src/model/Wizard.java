package model;

public class Wizard extends PlayerCharacter {
    public Wizard(String name) {
        super(name, 90);
        getInventory()[0] = new Weapon("Ancient Magic Wand", 18);
        getInventory()[1] = new Weapon("Fire Staff", 22);
        equipWeapon(0);
    }

    @Override
    public void attack(GameEntity target) {
        Weapon weapon = getEquippedWeapon();
        int base = weapon.getBaseDamage();
        int randomOffset = random.nextInt(12);
        int finalDamage = base + randomOffset;
        
        System.out.println("\n🔮 " + getName() + " casts a spell using their " + weapon.getWeaponName() + "!");
        target.takeDamage(finalDamage);
        System.out.println("💥 " + target.getName() + " health drops to: " + target.getHealth());
    }
}