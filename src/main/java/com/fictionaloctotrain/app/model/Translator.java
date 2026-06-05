package com.fictionaloctotrain.app.model;

import static com.fictionaloctotrain.app.model.Word.toPig;
import static com.fictionaloctotrain.app.model.Word.toEnglish;

import java.util.Scanner;

/**
 * Contains the logic for converting from pig latin to english and back
 */
public class Translator {
    /**
     * Translates an English sentence into one of Pig-Latin.
     * 
     * @param theSentence The sentence with which you translate.
     * @return The translated sentence.
     * 
     */
    public static String englishToPig(String theSentence) {
        StringBuilder result = new StringBuilder();

        try (Scanner scanner = new Scanner(theSentence)) {
            while (scanner.hasNext()) {
                String word = scanner.next();
                result.append(toPig(word));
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
                result.append(toEnglish(word));
            }
        } catch (Exception e) {
            System.err.println("Error in pigToEnglish: " + e);
        }
        return result.toString().trim();
    }
}
