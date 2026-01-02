/*
 * Course: CSC-1120
 * Lab 11 - Morse Code Decoder
 * Name: Korvan Nameni
 * Last Updated: 11/16/25
 */
package namenik;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Objects;

/**
 * morse encoder driver
 */
public class MorseDriver extends Application {
    private static Stage stag;
    @Override
    public void start(Stage stage) {
        try {
            stag = stage;
            Parent root = FXMLLoader.load(Objects.requireNonNull(
                    getClass().getResource("morseEncoder.fxml")));
            stage.setScene(new Scene(root));
            stage.setTitle("More Encoder");
            stage.show();

        } catch (IOException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR, "IOException");
            System.out.println("massage: " + e.getMessage());
            alert.show();
        }
    }

    /**
     * getStage
     * @return stage
     */
    public static Stage get() {
        return stag;
    }
}
