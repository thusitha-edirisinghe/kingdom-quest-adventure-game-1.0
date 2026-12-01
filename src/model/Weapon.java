package model;

public class Weapon {
    private String weaponName;
    private int baseDamage;
    
    public Weapon(String name,int baseDamage){
        this.weaponName = name;
        this.baseDamage = baseDamage;
    }
    
    public String getWeaponName(){return weaponName;}
    public int getBaseDamage(){return baseDamage;}
}
