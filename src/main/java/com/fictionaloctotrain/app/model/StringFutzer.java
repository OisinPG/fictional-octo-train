package com.fictionaloctotrain.app.model;

/**
 * Futzes with Strings, lets you modify them or check them.
 */
public class StringFutzer {
    /**
     * Tells you if a character is a vowel (y included)
     * 
     * @param theCharacter The character you'll be tested
     * @return If the inputted character is a vowel
     */
    public static boolean isVowel(char theCharacter) {
        return "AEIOUYaeiouy".indexOf(theCharacter) != -1;
    }

    /**
     * Tells you if a character is capitalized
     * 
     * @param theString The character we're testing
     * @return If the inputted character is capital
     */
    public static boolean isCapital(String theString) {
        if (theString.length() == 0) {
            return false;
        }

        return Character.isUpperCase( theString.charAt(0) );
    }

    /**
     * Capitalizes the inputted word.
     * 
     * @param theString The word that needs capitalizing
     * @return The word, capitalized
     */
    private static String capitalize(String theString) {
        if ( isCapital(theString) ) {
            return theString;
        } else if (theString.length() == 1) {
            return theString.toUpperCase();
        } else {
            return Character.toUpperCase(theString.charAt(0))
                + theString.substring(1).toLowerCase();
        }
    }

    /**
     * Formats theString based on certain parameters of theOriginal.
     *   + If theOriginal is capitalized then theString is capitalized
     */
    public static String format(String theOriginal, String theString) {
        if (isCapital(theOriginal)) {
            return capitalize(theString);
        } else {
            return theString;
        }
    }
}
