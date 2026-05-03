package kelimeoyunu;

import java.util.*;

/**
 * Main game logic for the English word chain game
 * Players take turns entering words starting with the last letter of previous word
 */
public class Game {
    private WordValidator validator;
    private String lastWord;
    private int currentPlayer; // 1: Player 1, 2: Player 2
    private Set<String> usedWords;
    private int player1Score;
    private int player2Score;
    private List<String> wordHistory;

    public Game(WordValidator validator) {
        this.validator = validator;
        this.usedWords = new HashSet<>();
        this.wordHistory = new ArrayList<>();
        this.lastWord = null;
        this.currentPlayer = 1;
        this.player1Score = 0;
        this.player2Score = 0;
    }

    /**
     * Starts and runs the main game loop
     * @param scanner Scanner for reading user input
     */
    public void play(Scanner scanner) {
        System.out.println("=== ENGLISH WORD CHAIN GAME ===");
        System.out.println("Rules: Each word must start with the last letter of the previous word");
        System.out.println("Words cannot be repeated. Valid English words only!\n");
        System.out.println("Dictionary contains " + validator.getDictionarySize() + " words.\n");
        
        // Player 1 enters the first word
        while (true) {
            System.out.print("Player 1, enter the starting word: ");
            String firstWord = scanner.nextLine().trim().toLowerCase();
            
            if (!validator.isValidWord(firstWord)) {
                System.out.println("ERROR: '" + firstWord + "' is not in the dictionary!");
                System.out.println("Please enter a valid English word.\n");
                continue;
            }
            
            lastWord = firstWord;
            usedWords.add(lastWord);
            wordHistory.add(lastWord);
            player1Score++;
            System.out.println("✓ Starting word: " + lastWord.toUpperCase());
            System.out.println("Player 1 score: " + player1Score);
            System.out.println("Word chain: [" + lastWord + "]\n");
            break;
        }
        
        // Switch to player 2
        currentPlayer = 2;
        
        // Main game loop
        while (true) {
            String playerName = (currentPlayer == 1) ? "Player 1" : "Player 2";
            char lastLetter = lastWord.charAt(lastWord.length() - 1);
            
            System.out.println("┌─────────────────────────────────┐");
            System.out.println("│ " + playerName + "'s turn");
            System.out.println("│ Last word: " + lastWord);
            System.out.println("│ Required starting letter: '" + lastLetter + "'");
            System.out.println("│ Words used: " + usedWords.size() + "/" + validator.getDictionarySize());
            System.out.println("└─────────────────────────────────┘");
            
            System.out.print("Your word: ");
            String enteredWord = scanner.nextLine().trim().toLowerCase();
            
            // Check for quit command
            if (enteredWord.equals("quit") || enteredWord.equals("exit")) {
                System.out.println("\nGame ended by player!");
                showFinalStats();
                return;
            }
            
            // Check for help command
            if (enteredWord.equals("help")) {
                showHelp(lastLetter);
                continue;
            }
            
            // Check for empty input
            if (enteredWord.isEmpty()) {
                System.out.println("ERROR: Please enter a word!\n");
                continue;
            }
            
            // Check if word exists in dictionary
            if (!validator.isValidWord(enteredWord)) {
                System.out.println("ERROR: '" + enteredWord + "' is not in the dictionary!");
                System.out.println("Type 'help' to see suggestions or try another word.\n");
                continue;
            }
            
            // Check if word was already used
            if (usedWords.contains(enteredWord)) {
                System.out.println("ERROR: '" + enteredWord + "' has already been used before!");
                System.out.println("Used words: " + String.join(", ", wordHistory));
                System.out.println();
                continue;
            }
            
            // Check if word starts with correct letter
            if (!validator.startsWithLastLetter(lastWord, enteredWord)) {
                System.out.println("ERROR: Word must start with '" + lastLetter + "'!");
                System.out.println("You entered '" + enteredWord + "' which starts with '" + enteredWord.charAt(0) + "'\n");
                continue;
            }
            
            // Valid word - update game state
            usedWords.add(enteredWord);
            wordHistory.add(enteredWord);
            lastWord = enteredWord;
            
            // Update score based on current player
            if (currentPlayer == 1) {
                player1Score++;
            } else {
                player2Score++;
            }
            
            // Display game status
            System.out.println("\n✓ VALID WORD!");
            System.out.println("Word added: " + enteredWord);
            System.out.println("Chain length: " + wordHistory.size());
            System.out.println("Word chain: " + String.join(" → ", wordHistory));
            System.out.println("Score → Player 1: " + player1Score + " | Player 2: " + player2Score);
            System.out.println();
            
            // Check if dictionary is exhausted
            if (usedWords.size() == validator.getDictionarySize()) {
                System.out.println("🏆 AMAZING! You've used all words in the dictionary! 🏆");
                showFinalStats();
                return;
            }
            
            // Switch to other player
            currentPlayer = (currentPlayer == 1) ? 2 : 1;
        }
    }
    
    /**
     * Shows help with word suggestions
     * @param letter The letter words must start with
     */
    private void showHelp(char letter) {
        System.out.println("\n=== HELP ===");
        System.out.println("Find words starting with '" + letter + "':");
        System.out.println("Example words: ");
        
        int count = 0;
        for (String word : validator.getClass().getDeclaredFields().toString().getBytes(), letter) {
            // This is a simplified version - in practice, you'd need to search the dictionary
        }
        
        // Simple suggestion list
        String[] suggestions = {
            "apple", "ant", "animal", "art", "arm", "ask", "all", "any",
            "baby", "ball", "big", "book", "blue", "black", "boy", "bird",
            "cat", "car", "cold", "call", "come", "can", "city", "child",
            "day", "dog", "door", "dark", "dance", "dream", "drink", "drive"
        };
        
        System.out.print("Suggestions: ");
        for (String word : suggestions) {
            if (word.charAt(0) == letter && !usedWords.contains(word) && validator.isValidWord(word)) {
                System.out.print(word + ", ");
                count++;
                if (count >= 5) break;
            }
        }
        
        if (count == 0) {
            System.out.println("No common suggestions found. Try being creative!");
        }
        System.out.println("\n");
    }
    
    /**
     * Shows final game statistics
     */
    private void showFinalStats() {
        System.out.println("\n╔════════════════════════════════════╗");
        System.out.println("║           GAME OVER                ║");
        System.out.println("╚════════════════════════════════════╝");
        System.out.println("Total words played: " + wordHistory.size());
        System.out.println("Word chain: " + String.join(" → ", wordHistory));
        System.out.println("\nFINAL SCORES:");
        System.out.println("Player 1: " + player1Score + " points");
        System.out.println("Player 2: " + player2Score + " points");
        
        if (player1Score > player2Score) {
            System.out.println("🏆 PLAYER 1 WINS! 🏆");
        } else if (player2Score > player1Score) {
            System.out.println("🏆 PLAYER 2 WINS! 🏆");
        } else {
            System.out.println("🤝 IT'S A TIE! 🤝");
        }
    }
    
    /**
     * Displays current game statistics
     */
    public void showStats() {
        System.out.println("\n=== GAME STATISTICS ===");
        System.out.println("Total words used: " + usedWords.size());
        System.out.println("Player 1 score: " + player1Score);
        System.out.println("Player 2 score: " + player2Score);
        System.out.println("Last word played: " + lastWord);
        System.out.println("Word chain: " + String.join(" → ", wordHistory));
    }
}