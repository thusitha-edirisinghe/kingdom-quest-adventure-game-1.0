
package model;

import java.util.Scanner;

public class BattleSimulation {
    
    public static boolean startBattle(PlayerCharacter player, Enemy enemy, Scanner scanner) {
        System.out.println("\n[Event] Player See Enemy!");
        System.out.println("[Status] Player Enter Battle - With Full Health");
        player.restoreFullHealth();
        enemy.restoreFullHealth();

        System.out.println("\n==============================================");
        System.out.println("    💥 BATTLE BEGINS: " + player.getName() + " VS " + enemy.getName() + " 💥");
        System.out.println("==============================================");
        
        while (player.isAlive() && enemy.isAlive()) {
            System.out.println("\n--- Your Turn (" + player.getHealth() + " HP) ---");
            System.out.println("1. Attack with " + player.getInventory()[0].getWeaponName());
            System.out.println("2. Attack with " + player.getInventory()[1].getWeaponName());
            System.out.println("3. Defend / Skip Turn");
            System.out.print("Choose your action (1-3): ");
            
            String choice = scanner.next();

            if (choice.equals("1")) {
                player.equipWeapon(0); 
                player.attack(enemy);
            } else if (choice.equals("2")) {
                player.equipWeapon(1); 
                player.attack(enemy);
            } else if (choice.equals("3")) {
                System.out.println("You stand defensively. The enemy attacks while you wait!");
            } else {
                System.out.println("[Warning] Invalid command! The enemy takes advantage of your hesitation!");
            }

            if (enemy.isAlive()) {
                enemy.attack(player);
                if (!player.isAlive()) {
                    System.out.println("\n💀 Defeat - no Points!");
                    return false; 
                }
            } else {
                System.out.println("\n🏆 Victory - loot, Points!");
                return true; 
            }
        }
        return false;
    }
}
