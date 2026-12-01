package model;

public class Warrior extends PlayerCharacter {
    public Warrior(String name) {
        super(name, 150); 
        getInventory()[0] = new Weapon("Heavy Broadsword", 15);
        getInventory()[1] = new Weapon("Steel Javelin", 10);
        equipWeapon(0); 
    }
 
    @Override
    public void attack(GameEntity target) {
        Weapon weapon = getEquippedWeapon(); 
        int base = weapon.getBaseDamage();
        int randomOffset = random.nextInt(10);
        int finalDamage = base + randomOffset;
        
        System.out.println("\n⚔️ " + getName() + " attacks using their " + weapon.getWeaponName() + "!");
        target.takeDamage(finalDamage);
        System.out.println("💥 " + target.getName() + " health drops to: " + target.getHealth());
    }
}