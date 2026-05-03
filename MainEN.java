package kelimeoyunu;

import java.util.Scanner;

/**
 * Main entry point for the English Word Chain Game
 * Two players take turns creating a word chain based on last letters
 */
public class MainEN {
    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║     WELCOME TO ENGLISH WORD GAME      ║");
        System.out.println("║     Word Chain - Last Letter Game     ║");
        System.out.println("╚════════════════════════════════════════╝");
        
        // Create validator with English dictionary
        WordValidator validator = new WordValidator();
        System.out.println("\n✓ Dictionary loaded successfully!");
        System.out.println("✓ Total words available: " + validator.getDictionarySize());
        
        // Create and start the game
        Game game = new Game(validator);
        Scanner scanner = new Scanner(System.in);
        
        try {
            game.play(scanner);
        } catch (Exception e) {
            System.out.println("An error occurred: " + e.getMessage());
            e.printStackTrace();
        } finally {
            scanner.close();
        }
        
        System.out.println("\nThanks for playing!");
    }
}