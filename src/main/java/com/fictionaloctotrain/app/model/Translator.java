package com.fictionaloctotrain.app.model;

import java.util.Map;
import java.util.Scanner;
import java.util.Set;

public class Translator {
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
        NOLETTERS, // Stuff like "!!!!"
        NOTLETTERLETTER // Stuff like "2#@*&(#@Hello" should be "#@*&(#@Hello2ay"
                        // Only used for English -> Pig
    }

    /** Pair used to pair words with their punctuation */
    private record Pair(String word, String punctuation) {}

    /**
     * Simple helper method, tells you if a character is a vowel (y included)
     * 
     * @param theCharacter The character you'll be tested
     * @return true = vowel, false = consonant
     */
    private static boolean isVowel(char theCharacter) {
        return "AEIOUYaeiouy".indexOf(theCharacter) != -1;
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
        if (!theWord.matches(".*[a-zA-Z].*")) { return wordType.NOLETTERS; }
        else if (isVowel(theWord.charAt(0))) { return wordType.VOWEL; } 
        else if (theWord.length() == 1) { return wordType.CONSONANT; }
        else if (isVowel(theWord.charAt(1))) { return wordType.CONSONANTVOWEL; }
        else if (Character.isLetter(theWord.charAt(1))) { return wordType.CONSONANTCONSONANT; }
        else { return wordType.NOTLETTERLETTER; }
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
        if (!theWord.matches(".*[a-zA-Z].*")) { return wordType.NOLETTERS; }
        if (theWord.length() < 3) { return wordType.NOLETTERS; } // Kinda using this like an "invalid"
        if (theWord.toLowerCase().endsWith(VOWEL_SUFFIX)) { return wordType.VOWEL; }
        if (!theWord.toLowerCase().endsWith(PIG_SUFFIX)) { return wordType.NOLETTERS; }
        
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

    /**
     * Gracefully removes the punctuation at the end of a word and returns it to you.
     * Note: It doesn't remove punctuation at the beginning or middle of a word,
     * they are assumed to be part of the word.
     * 
     * 
     * @param theWord The word we are removing the punctuation from.
     * @return <theWord without punctuation, the punctuation removed>
     */
    private static Pair removePunctuation(String theWord) {
        if (theWord.length() < 1) { return new Pair(theWord, null); }
        else if (!theWord.matches(".*[a-zA-Z].*")) { return new Pair(theWord, null); }
        else if (Character.isLetter( theWord.charAt(theWord.length() - 1) )) { return new Pair(theWord, null); }
        else { 
            StringBuilder punc = new StringBuilder();
            int pointer = theWord.length() - 1;
            while ( !Character.isLetter(theWord.charAt(pointer)) ) {
                punc.append(theWord.charAt(pointer));
                pointer--;
            }
            return new Pair( theWord.substring(0, pointer + 1), punc.toString() );
         }
    }
    
    /**
     * Translates an English sentence into one of Pig-Latin.
     * 
     * @param theSentence The sentence with which you translate.
     * @return The translated sentence.
     * 
     */
    public static String englishToPig(String theSentence) {
        final int CLUSTER_SIZE = 2;
        StringBuilder result = new StringBuilder();

        try (Scanner scanner = new Scanner(theSentence)) {
            while (scanner.hasNext()) {
                String word = scanner.next();
                Pair punctuation = removePunctuation(word);
                word = punctuation.word;
                wordType type = englishWordType(word);
                
                switch (type) {
                    case NOLETTERS:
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
                    case NOTLETTERLETTER:
                        result.append(word.substring(1, word.length()))
                            .append(word.charAt(0))
                            .append(PIG_SUFFIX);
                        break;
                        case CONSONANTVOWEL: {
                        char firstLetter = word.charAt(0);
                        String remaining =
                            word.substring(1);
                        
                        if (Character.isUpperCase(firstLetter)) {
                            if (remaining.length() > 1) {
                                result.append(
                                    Character.toUpperCase(
                                        remaining.charAt(0)
                                    )
                                );
                                result.append(remaining.substring(1));
                            } else {
                                result.append(remaining.toUpperCase());
                            }
                        } else {
                            result.append(remaining);
                        }

                        result.append(Character.toLowerCase(firstLetter))
                            .append(PIG_SUFFIX);

                        break;
                    }
                    case CONSONANTCONSONANT: {
                        String cluster =
                            word.substring(0, CLUSTER_SIZE);
                        String remaining =
                            word.substring(CLUSTER_SIZE);

                        if (Character.isUpperCase(word.charAt(0))) {
                            if (!remaining.isEmpty()) {
                                result.append(Character.toUpperCase(remaining.charAt(0)));
                                if (remaining.length() > 1) {
                                    result.append(remaining.substring(1));
                                }
                            }
                            result.append(cluster.toLowerCase());
                        } else {
                            result.append(remaining)
                                .append(cluster);
                        }
                        result.append(PIG_SUFFIX);
                        break;
                    }
                }
                if (punctuation.punctuation != null) {
                    result.append(punctuation.punctuation);
                }
                
                result.append(SPACE);
            }
        } catch (Exception e) {
            System.err.println("Error in englishToPig: " + e);
        }

        return result.toString();
    }

    public static String pigToEnglish(String theSentence) {
        StringBuilder result = new StringBuilder();

        try (Scanner scanner = new Scanner(theSentence)) {
            while (scanner.hasNext()) {
                String word = scanner.next();
                Pair punctuation = removePunctuation(word);
                word = punctuation.word;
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
                    case NOLETTERS:
                        result.append(word);
                        break;
                }
                if (punctuation.punctuation != null) {
                    result.append(punctuation.punctuation);
                }
                
                result.append(SPACE);
            }
        } catch (Exception e) {
            System.err.println("Error in pigToEnglish: " + e);
        }
        return result.toString().trim();
    }
}
