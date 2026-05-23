package com.fictionaloctotrain.app.model;

import com.fictionaloctotrain.app.model.Translator;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TranslatorTest {
    // ~~~~~~~~~~~~englishToPig tests~~~~~~~~~~~~~~~

    // VOWEL: starts with a vowel -> append "way"
    @Test
    void englishToPig_vowelWord_appendsWay() {
        assertEquals("appleway ", Translator.englishToPig("apple"));
    }

    @Test
    void englishToPig_vowelWordUppercase_appendsWay() {
        assertEquals("Appleway ", Translator.englishToPig("Apple"));
    }

    // CONSONANT: single consonant letter -> append "ay"
    @Test
    void englishToPig_singleConsonant_appendsAy() {
        assertEquals("bay ", Translator.englishToPig("b"));
    }

    // CONSONANTVOWEL: move first consonant to end, append "ay"
    @Test
    void englishToPig_consonantVowelWord_movesConsonant() {
        assertEquals("igpay ", Translator.englishToPig("pig"));
    }

    @Test
    void englishToPig_consonantVowelWordUppercase_preservesCapitalization() {
        assertEquals("Igpay ", Translator.englishToPig("Pig"));
    }

    // CONSONANTCONSONANT: move two-letter cluster to end, append "ay"
    @Test
    void englishToPig_consonantClusterWord_movesCluster() {
        assertEquals("ackblay ", Translator.englishToPig("black"));
    }

    @Test
    void englishToPig_consonantClusterWordUppercase_preservesCapitalization() {
        assertEquals("Ackblay ", Translator.englishToPig("Black"));
    }

    // Multi-word sentences
    @Test
    void englishToPig_sentence_translatesEachWord() {
        assertEquals("igpay atinlay ", Translator.englishToPig("pig latin"));
    }

    @Test
    void englishToPig_mixedSentence_translatesCorrectly() {
        assertEquals("ethay uickqay ownbray oxfay ", Translator.englishToPig("the quick brown fox"));
    }

    // Edge cases
    @Test
    void englishToPig_emptyString_returnsEmpty() {
        assertEquals("", Translator.englishToPig(""));
    }

    @Test
    void englishToPig_singleVowel_appendsWay() {
        assertEquals("away ", Translator.englishToPig("a"));
    }   

    // ~~~~~~~~~~~~~~pigToEnglish tests~~~~~~~~~~~~~~~~~~~~

    // VOWEL: ends with "way" -> strip suffix
    @Test
    void pigToEnglish_vowelWord_stripsWay() {
        assertEquals("apple", Translator.pigToEnglish("appleway"));
    }

    // CONSONANT: single consonant + "ay" -> first char only
    @Test
    void pigToEnglish_singleConsonant_returnsConsonant() {
        assertEquals("b", Translator.pigToEnglish("bay"));
    }

    // CONSONANTVOWEL: move last char of base back to front
    @Test
    void pigToEnglish_consonantVowelWord_restoresWord() {
        assertEquals("pig", Translator.pigToEnglish("igpay"));
    }

    // CONSONANTCONSONANT: move last two chars of base back to front
    @Test
    void pigToEnglish_consonantClusterWord_restoresWord() {
        assertEquals("black", Translator.pigToEnglish("ackblay"));
    }

    // Multi-word sentences
    @Test
    void pigToEnglish_sentence_translatesEachWord() {
        assertEquals("pig latin", Translator.pigToEnglish("igpay atinlay"));
    }

    @Test
    void pigToEnglish_mixedSentence_translatesCorrectly() {
        assertEquals("the quick brown fox", Translator.pigToEnglish("ethay uickqay ownbray oxfay"));
    }

    // Edge cases
    @Test
    void pigToEnglish_emptyString_returnsEmpty() {
        assertEquals("", Translator.pigToEnglish(""));
    }

    // ~~~~~~Round-trip tests (englishToPig -> pigToEnglish)~~~~~~

    @Test
    void roundTrip_vowelWord_returnsOriginal() {
        String original = "apple";
        assertEquals(original, Translator.pigToEnglish(Translator.englishToPig(original).trim()));
    }

    @Test
    void roundTrip_consonantVowelWord_returnsOriginal() {
        String original = "pig";
        assertEquals(original, Translator.pigToEnglish(Translator.englishToPig(original).trim()));
    }

    @Test
    void roundTrip_consonantClusterWord_returnsOriginal() {
        String original = "black";
        assertEquals(original, Translator.pigToEnglish(Translator.englishToPig(original).trim()));
    }

    @Test
    void roundTrip_sentence_returnsOriginal() {
        String original = "the quick brown fox";
        assertEquals(original, Translator.pigToEnglish(Translator.englishToPig(original).trim()));
    }
}