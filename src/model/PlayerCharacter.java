package model;

public abstract class PlayerCharacter extends GameEntity {
    private int experiencePoints = 0;
    private int level = 1;
    private Weapon[] inventory; 
    private Weapon equippedWeapon; 
    private Quest currentQuest;

    public PlayerCharacter(String name, int maxHealth) {
        super(name, maxHealth);
        this.inventory = new Weapon[2]; 
    }

    public Weapon[] getInventory() { return inventory; }
    public Quest getCurrentQuest() { return currentQuest; }
    public void setQuest(Quest quest) { this.currentQuest = quest; }
    public int getLevel() { return level; }

    
    public void equipWeapon(int index) {
        if (index >= 0 && index < inventory.length && inventory[index] != null) {
            this.equippedWeapon = inventory[index];
        }
    }
    
    public Weapon getEquippedWeapon() { return equippedWeapon; }

    public void gainXP(int amount) {
        this.experiencePoints += amount;
        System.out.println("[XP] Gained " + amount + " Experience Points!");
        if (this.experiencePoints >= 100) {
            level++;
            this.experiencePoints = 0;
            System.out.println("⭐ LEVEL UP! You progressed to Level " + level + "!");
        }
    }

    
    public void gainXP(Quest completedQuest) {
        System.out.println("[Quest] Finished: " + completedQuest.getQuestName());
        gainXP(completedQuest.getXpReward());
    }
}
