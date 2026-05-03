package kelimeoyunu;

import java.util.*;

/**
 * Validates words against an English dictionary and checks game rules
 */
public class WordValidator {
    private Set<String> wordSet;

    public WordValidator() {
        // Manually added English words for the game
        wordSet = new HashSet<>();
        String[] words = {
            "apple", "elephant", "table", "egg", "green", "night", "tiger", "red",
            "dog", "cat", "bird", "fish", "lion", "tiger", "bear", "wolf",
            "house", "car", "book", "pen", "desk", "chair", "door", "window",
            "happy", "sad", "big", "small", "hot", "cold", "new", "old",
            "run", "walk", "talk", "listen", "watch", "read", "write", "draw",
            "mother", "father", "brother", "sister", "friend", "teacher", "student",
            "computer", "phone", "television", "radio", "camera", "lamp", "clock",
            "water", "fire", "earth", "wind", "rain", "snow", "sun", "moon", "star",
            "school", "university", "library", "hospital", "park", "garden", "market",
            "summer", "winter", "spring", "autumn", "monday", "tuesday", "wednesday",
            "coffee", "tea", "milk", "bread", "cheese", "fruit", "vegetable", "meat"
        };
        for (String w : words) {
            wordSet.add(w);
        }
    }

    /**
     * Checks if a word exists in the dictionary
     * @param word The word to check
     * @return true if word exists, false otherwise
     */
    public boolean isValidWord(String word) {
        return wordSet.contains(word);
    }

    /**
     * Checks if the new word starts with the last letter of the previous word
     * @param previousWord The previous word played
     * @param newWord The new word to check
     * @return true if the first letter of newWord matches last letter of previousWord
     */
    public boolean startsWithLastLetter(String previousWord, String newWord) {
        if (previousWord == null || previousWord.isEmpty()) return true;
        char lastLetter = previousWord.charAt(previousWord.length() - 1);
        char firstLetter = newWord.charAt(0);
        return lastLetter == firstLetter;
    }
    
    /**
     * Gets the current size of the dictionary
     * @return number of words in dictionary
     */
    public int getDictionarySize() {
        return wordSet.size();
    }
    
    /**
     * Adds a new word to the dictionary (optional feature)
     * @param word Word to add
     * @return true if added, false if already exists
     */
    public boolean addWord(String word) {
        if (wordSet.contains(word)) {
            return false;
        }
        wordSet.add(word);
        return true;
    }
}