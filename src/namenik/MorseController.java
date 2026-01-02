/*
 * Course: CSC1020
 * Morse Code Decoder
 * Name: Korvan Nameni
 * Last Updated: 10/28/2025
 */
package namenik;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextArea;
import javafx.stage.Stage;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * MorseController
 */
public class MorseController {

    private static MorseTree<Character> morseTree;

    @FXML
    private TextArea inputArea;

    @FXML
    private TextArea outputArea;

    @FXML private Stage stage;



    private final List<String> errorMessages = new ArrayList<>();

    private void setTree(MorseTree<Character> tree) {
        morseTree = tree;
    }

    public void setStage(Stage stag) {
        stage = stag;
    }
    /**
     * Add an error message to the internal list
     * @param message message
     */
    public void addError(String message) {
        errorMessages.add(message);
    }

    /** Display errors (placeholder for alert in GUI) */
    private void displayErrors() {
        if (!errorMessages.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            for (String error : errorMessages) {
                sb.append(error).append(System.lineSeparator());
                Alert a = new Alert(Alert.AlertType.ERROR, error);
                a.setTitle("Alert");
                a.show();
            }
            System.err.println("Errors:\n" + sb);
            errorMessages.clear();
        }
    }

    /**
     * decode input
     */
    @FXML
    private void decodeInput() {
        if(morseTree != null) {
            String input = inputArea.getText().trim();
            if (!input.isEmpty()) {
                String[] tokens = input.split("\\s+");
                StringBuilder decoded = new StringBuilder();

                for (String token : tokens) {
                    try {
                        morseTree.decode(token).ifPresent(decoded::append);
                    } catch (IllegalArgumentException e) {
                        addError("Warning: skipping: " + token);
                    }
                }

                outputArea.setText(decoded.toString());
                displayErrors();
            } else {
                outputArea.clear();
            }
        } else {
            addError("MorseTree not loaded");
            displayErrors();
        }


    }

    @FXML
    private void clearText() {
        inputArea.clear();
        outputArea.clear();
    }

    @FXML
    private void loadDecoder() {
        try {
            Path morseFile = Path.of("data", "morseCode.txt");
            morseTree = MorseDecoder.loadDecoder(morseFile);
        } catch (IOException e) {
            addError("Failed to load decoder: " + e.getMessage());
            displayErrors();
        }
    }

    @FXML
    private void loadMessage() {
        // Placeholder: Could implement FileChooser to load message file
        decodeInput();
    }

    @FXML
    private void exitApplication() {
        System.exit(0);
    }

    /**
     * display errors if necessary
     */
    public void displayErrorsIfNecessary() {
        if (!errorMessages.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            for (String error : errorMessages) {
                sb.append(error).append(System.lineSeparator());
            }
            // Display errors in the console or GUI as needed
            System.err.println(sb.toString());
            // Clear the list after displaying
            errorMessages.clear();
        }
    }
}