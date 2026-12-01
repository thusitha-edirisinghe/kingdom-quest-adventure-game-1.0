package model;

import java.util.Scanner;

public class KingdomQuestMain {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("                                     |>~~~");
        System.out.println("                                    / \\\\");
        System.out.println("                     |>            /   \\\\");
        System.out.println("                    / \\\\          /_____\\\\");
        System.out.println("                   /___\\\\        |=  _  =|");
        System.out.println("                  |  _  |        |  |_|  |                       |>");
        System.out.println("                  | |_| |        |       |                      / \\\\");
        System.out.println("                  |     |        |   _   |                     /___\\\\");
        System.out.println("                  |  _  |        |  |_|  |                    |  _  |");
        System.out.println("                  | |_| |  /\\\\   |       |                    | |_| |");
        System.out.println("                  |     | /  \\\\  |  ___  |                    |     |");
        System.out.println("                  |_____|/____\\\\ | |   | |                    |_____|");
        System.out.println("                 /  _   _   _  \\\\| |___| |                   /       \\\\");
        System.out.println("                /  |_| |_| |_|  \\\\|      |                  /_________\\\\");
        System.out.println("               |_________________|_______|                 |  _   _   |");
        System.out.println("      /\\\\      |  _   _   _   _  |       |                |  |_| |_|  |");
        System.out.println("     /  \\\\     | |_| |_| |_| |_| | [   ] |    /\\\\         |           |");
        System.out.println("    /____\\\\    |                 |_______|   /  \\\\       /|___________|\\\\");
        System.out.println("   |  _   |    |   /=========\\\\  |       |  /____\\\\     / |           | \\\\");
        System.out.println("  /| |_|  |\\\\  |  /           \\\\ |  _ _  | |  _   |    /  |  _   _    |  \\\\");
        System.out.println(" / |      | \\\\ | /_____________\\\\| |_|_| | | |_|  |   /   | |_| |_|   |   \\\\");
        System.out.println("|  |______|  | | |             | |       | |      |  |____|___________|____|");
        System.out.println("|  |  _   |  |_|_|  _   _   _  |_|_  _   |_|______|__|  _   _   _   _   _  |");
        System.out.println("|  | |_|  |  |   | |_| |_| |_| |   | |_| |  _   _    | |_| |_| |_| |_| |_| |");
        System.out.println("|  |      |  |   |             |   |     | |_| |_|   |                     |");
        System.out.println("|__|______|__|___|_____/\\\\_____|___|_____|___________|_____________________|");
        System.out.println("|  _   _  |  |  _   _ /  \\\\ _  |  _   _  |           |                     |");
        System.out.println("| |_| |_| |  | |_| |_|/____\\\\| | |_| |_| |  /=====\\\\ |     /=========\\\\    |");
        System.out.println("|         |  |        |    |   |         | /       \\\\|    / |   _   | \\\\   |");
        System.out.println("|         |  |        |    |   |         ||         ||   |  |  / \\\\  |  |  |");
        System.out.println("|_________|__|________|____|___|_________||    _    ||___|__| | | | |  |___|");
        System.out.println("   /\\\\  /\\\\  |  _   _   _   _  |  /\\\\  /\\\\ ||   / \\\\  ||  /\\\\ || | | |  ||");
        System.out.println("  /__\\\\/__\\\\ | |_| |_| |_| |_| | /__\\\\/__\\\\||  |   |  || /__\\\\||_| |_|  ||");
        System.out.println("  ||  ||     |_________________|  ||  ||  ||__|___|__||  ||  ||       ||");
        System.out.println("");
        System.out.println(" Welcome To Kingdom Quest Adventure Game 👑 ");
        
        
        System.out.println("==============================================");
        System.out.println("                  Start Game                  ");
        System.out.println("==============================================");
        
        System.out.println("[System] Loading Weapons and Data Modules...");
        System.out.println("[System] Loading Enemies...");
        Enemy wildOrc = new Enemy("Feral Desert Orc", 90, 12);
        
        System.out.println("[System] Loading Player Characters...");
        PlayerCharacter player = null;

        while (player == null) {
            System.out.println("\n--- Selected Character Generation Menu ---");
            System.out.println("1. Play as a Warrior");
            System.out.println("2. Play as an Archer");
            System.out.println("3. Play as a Wizard");
            System.out.print("Choose your option (1-3): ");
            
            try {
                String inputStr = scanner.next();
                int selection = Integer.parseInt(inputStr); 
                
                switch (selection) {
                    case 1:
                        player = new Warrior("Arthur the Warrior");
                        break;
                    case 2:
                        player = new Archer("Robin the Archer");
                        break;
                    case 3:
                        player = new Wizard("Merlin the Wizard");
                        break;
                    default:
                        System.out.println("[Alert] Selection out of bounds. Pick a number from 1 to 3.");
                }
            } catch (NumberFormatException e) {
                System.out.println("[Exception Handle] Error: Alphabetical input detected. Please enter a valid menu number.");
            }
        }

        System.out.println("\n[System] Character generation success: Initialized " + player.getName());
        
        Quest basicQuest = new Quest("Defeat the Wild Feral Orc", 60);
        player.setQuest(basicQuest);
        System.out.println("[Quest Log] Active Goal: " + player.getCurrentQuest().getQuestName());

        boolean applicationActive = true;
        while (applicationActive) {
            boolean battleWon = BattleSimulation.startBattle(player, wildOrc, scanner);

            if (battleWon) {
                System.out.println("\n--- Node: Level Progress, Experience Points ---");
                player.gainXP(player.getCurrentQuest()); 
                System.out.println("Adventure completed successfully!");
                applicationActive = false; 
            } else {
                System.out.println("\n--- Node: Respawn / Return to Quests ---");
                System.out.println("You safely respawn back in town next to the Quest tracking board.");
                System.out.print("Do you want to try the quest again? (y/n): ");
                String retryChoice = scanner.next();
                
                if (!retryChoice.equalsIgnoreCase("y")) {
                    applicationActive = false;
                    System.out.println("\nExiting application. Thank you for playing the prototype!");
                }
            }
        }
        scanner.close();
    }
}
