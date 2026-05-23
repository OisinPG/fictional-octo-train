package com.fictionaloctotrain.app.controller;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import com.fictionaloctotrain.app.model.Translator;

public class MainController {
    @FXML private ComboBox<String> directionCombo;

    @FXML private TextArea originalText;

    @FXML private TextArea translatedText;

    @FXML
    private void initialize() {
        originalText.textProperty().addListener((obs, oldVal, newVal) -> translate(newVal));
        directionCombo.valueProperty().addListener((obs, oldVal, newVal) -> translate(originalText.getText()));
    }

    private void translate(String input) {
        if (input == null || input.isBlank()) {
            translatedText.setText("");
            return;
        }

        String result;
        if ("English -> Pig".equals(directionCombo.getValue())) {
            result = Translator.englishToPig(input);
        } else {
            result = Translator.pigToEnglish(input);
        }

        translatedText.setText(result);
    }
}