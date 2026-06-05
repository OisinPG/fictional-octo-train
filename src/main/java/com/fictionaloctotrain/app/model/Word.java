package com.fictionaloctotrain.app.model;

import java.util.Map;
import java.util.Set;

import static com.fictionaloctotrain.app.model.StringFutzer.format;
import static com.fictionaloctotrain.app.model.StringFutzer.isVowel;

/**
 * Word-per-word logic is stored here
 */
public class Word {
    private static final String PIG_SUFFIX = "ay";
    private static final String VOWEL_SUFFIX = "way";
    private static final char SPACE = ' ';
    
    /** Possible consonant clusters in English (first letter -> second letter) */
    public static final Map<Character, Set<Character>> CLUSTERS =
        Map.ofEntries(
            Map.entry('b', Set.of('l', 'r')),
            Map.entry('c', Set.of('h', 'l', 'r', 'w')),
            Map.entry('d', Set.of('r', 'w')),
            Map.entry('f', Set.of('l', 'r')),
            Map.entry('g', Set.of('h', 'l', 'n', 'r', 'w')),
            Map.entry('k', Set.of('n', 'r')),
            Map.entry('p', Set.of('h', 'l', 'n', 'r', 's', 't')),
            Map.entry('s', Set.of('c', 'h', 'k', 'l', 'm', 'n', 'p', 't', 'w')),
            Map.entry('t', Set.of('h', 'r', 's', 'w')),
            Map.entry('w', Set.of('h', 'r')),
            Map.entry('z', Set.of('l'))
    );

    enum wordType {
        CONSONANTVOWEL,
        CONSONANTCONSONANT,
        VOWEL,  //Can be single- or multi- letter
        CONSONANT, //Denotes single-letter consonants specifically
        OTHER // Stuff like "!!!!"
    }

    /**
     * Determines the word type of english words.
     * 
     * @param theWord the Word whose type we're checking
     * @return The type of word, given as a wordType enum
     * @throws IllegalArgumentException If the inputted string has a length < 1
     */
    private static wordType englishWordType(String theWord) {
        if (theWord.length() < 1) { throw new IllegalArgumentException("Trying to get the word type of an empty string"); }
        if (!theWord.matches(".*[a-zA-Z].*")) { return wordType.OTHER; }
        else if (isVowel(theWord.charAt(0))) { return wordType.VOWEL; } 
        else if (theWord.length() == 1) { return wordType.CONSONANT; }
        else if (isVowel(theWord.charAt(1))) { return wordType.CONSONANTVOWEL; }
        else if (Character.isLetter(theWord.charAt(1))) { return wordType.CONSONANTCONSONANT; }
        else { return wordType.OTHER; }
    }

    /**
     * Determines which word type coorelated to the given pig-latin word.
     * 
     * @param theWord The Word whose type we're checking.
     * @return The type of word, given as a wordType enum
     * @throws IllegalArgumentException If the inputted string has a length < 1
     */
    private static wordType pigWordType(String theWord) {
        if (theWord.length() < 1) { throw new IllegalArgumentException("Trying to get the pig word type of an empty string"); }
        if (!theWord.matches(".*[a-zA-Z].*")) { return wordType.OTHER; }
        if (theWord.length() < 3) { return wordType.OTHER; }
        if (theWord.toLowerCase().endsWith(VOWEL_SUFFIX)) { return wordType.VOWEL; }
        if (!theWord.toLowerCase().endsWith(PIG_SUFFIX)) { return wordType.OTHER; }
        
        String base = theWord.substring(0, theWord.length() - 2);
        
        if (base.length() == 1) { return wordType.CONSONANT; }
        
        // Check whether final two chars form a valid cluster
        char first = Character.toLowerCase(base.charAt(base.length() - 2));
        char second = Character.toLowerCase(base.charAt(base.length() - 1));

        if (CLUSTERS.containsKey(first) &&
            CLUSTERS.get(first).contains(second)) {
            return wordType.CONSONANTCONSONANT;
        }

        return wordType.CONSONANTVOWEL;
    }

    public static String toPig(String word) {
        final int CLUSTER_SIZE = 2;
        StringBuilder result = new StringBuilder();

        wordType type = englishWordType(word);
        switch (type) {
            case OTHER:
                result.append(word);
                break;
            case VOWEL:
                result.append(word)
                    .append(VOWEL_SUFFIX);
                break;
            case CONSONANT:
                result.append(word)
                    .append(PIG_SUFFIX);
                break;
            case CONSONANTVOWEL: {
                char firstLetter = word.charAt(0);
                String remaining = word.substring(1);
                result.append(remaining)
                    .append(Character.toLowerCase(firstLetter))
                    .append(PIG_SUFFIX);

                break;
            }
            case CONSONANTCONSONANT: {
                String cluster =
                    word.substring(0, CLUSTER_SIZE);
                String remaining =
                    word.substring(CLUSTER_SIZE);

                result.append(remaining)
                    .append(cluster)
                    .append(PIG_SUFFIX);
                break;
            }
        }
        result.append(SPACE);

        return format( word, result.toString() );
    }

    public static String toEnglish(String word) {
        StringBuilder result = new StringBuilder();
        wordType type = pigWordType(word);
        
        switch (type) {
            case CONSONANTVOWEL: {
                String base = word.substring(0, word.length() - PIG_SUFFIX.length());
                char moved = base.charAt(base.length() - 1);
                result.append(moved)
                    .append(base.substring(0, base.length() - 1));

                break;
            }
            case CONSONANTCONSONANT: {
                String base = word.substring(0, word.length() - PIG_SUFFIX.length());
                String cluster = base.substring(base.length() - 2);
                result.append(cluster)
                    .append(base.substring(0, base.length() - 2));

                break;
            }
            case VOWEL:
                result.append(
                    word.substring(0, word.length() - VOWEL_SUFFIX.length())
                );
                break;
            case CONSONANT:
                result.append(word.charAt(0));
                break;
            case OTHER:
                result.append(word);
                break;
        }
        result.append(SPACE);

        return format( word, result.toString() );
    }
}
