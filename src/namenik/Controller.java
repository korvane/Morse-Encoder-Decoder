/*
 * Course: CSC-1120
 * Lab 11 - Morse Code Decoder
 * Name: Korvan Nameni
 * Last Updated: 11/11/25
 */
package namenik;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TextArea;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;
import javafx.scene.input.KeyCombination;
import javafx.scene.input.KeyEvent;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import javax.sound.sampled.LineUnavailableException;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Scanner;

/**
 * controler
 */
public class Controller {
    @FXML private Stage stage;
    @FXML private Stage stage2;
    @FXML private TextArea decoded;
    @FXML private TextArea encoded;
    @FXML private MenuItem open;
    @FXML private MenuItem save;
    @FXML private MenuItem play;
    @FXML private MenuItem quit;
    @FXML private MenuItem clear;
    @FXML private MenuItem about;
    private MorseController mc;
    /**
     * initialize
     */
    @FXML
    public void initialize() {
        open.setAccelerator(new KeyCodeCombination(KeyCode.O, KeyCombination.META_DOWN));
        save.setAccelerator(new KeyCodeCombination(KeyCode.S, KeyCombination.META_DOWN));
        play.setAccelerator(new KeyCodeCombination(KeyCode.P, KeyCombination.META_DOWN));
        quit.setAccelerator(new KeyCodeCombination(KeyCode.Q, KeyCombination.META_DOWN));
        clear.setAccelerator(new KeyCodeCombination(KeyCode.DELETE, KeyCombination.META_DOWN));
        about.setAccelerator(new KeyCodeCombination(KeyCode.H, KeyCombination.META_DOWN));
        try {
            MorseEncoder.loadTable(Paths.get("data/morseCode.txt"));
        } catch(IOException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR, "No table found.");
            alert.show();
        }
        stage = MorseDriver.get(); //get stage

        //set decoder stage
        try {
            stage2 = new Stage();
            FXMLLoader loader = new FXMLLoader(getClass().getResource("morsedecoder.fxml"));
            Scene scene = new Scene(loader.load());
            stage2.setTitle("Morse Decoder");
            stage2.setScene(scene);
            stage2.show();
        } catch(IOException e) {
            Alert a = new Alert(Alert.AlertType.ERROR, "IOException. ");
            e.getMessage();
            System.out.println("messsage: " + e);
            a.show();
        }
    }


    /**
     * Open
     */
    @FXML
    private void open() {
        FileChooser fc = new FileChooser();
        fc.setTitle("Open decoded text");
        fc.getExtensionFilters().add(new FileChooser.ExtensionFilter(".txt", "*.txt"));
        File selected = fc.showOpenDialog(stage.getScene().getWindow());
        if(selected != null) {
            try (Scanner s = new Scanner(selected.toPath())) {
                String st = "";
                while (s.hasNextLine()) { //add to input/output
                    st += s.nextLine() + "\n";
                }
                decoded.setText(st);
                encoded.setText(MorseEncoder.encodeMessage(st));
            } catch (IOException e) {
                Alert alert = new Alert(Alert.AlertType.ERROR, "IOException.");
                System.out.println("mmessage: " + e);
                alert.show();
            }
        }
    }

    /**
     * save
     */
    @FXML
    private void save() {
        FileChooser fc = new FileChooser();
        fc.setTitle("Save encoded text");
        fc.getExtensionFilters().add(new FileChooser.ExtensionFilter(".txt", "*.txt"));
        File f = fc.showSaveDialog(stage.getScene().getWindow());
        if (f != null) {
            try {
                Files.write(f.toPath(), encoded.getText().getBytes());
            } catch(IOException e) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setContentText("Error saving image: no location selected.");
                alert.showAndWait();
            }
        }
    }


    /**
     * handle delete key for clearing
     * @param e keyevent
     */
    public void handleKey(KeyEvent e) {
        if(e.getCode() == KeyCode.DELETE) {
            clear();
        }
    }
    /**
     * quit
     */
    @FXML
    private void quit() {
        System.exit(0);
    }

    /**
     * clear
     */
    @FXML
    private void clear() {
        decoded.setText("");
        encoded.setText("");
    }

    /**
     * about
     */
    @FXML
    private void about() {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setTitle("Instructions");
        a.setContentText("open a file. The resulting output is encoded in morse. " +
                "You cannot type into either box.");
    }

    /**
     * play
     */
    @FXML
    private void play() {
        if(!encoded.getText().isEmpty()) {
            try {
                for (int i = 0; i < encoded.getText().length(); i++) {
                    String t = encoded.getText().substring(i, i + 1);

                    if (t.equals(".")) {
                        MorseEncoder.playTone(true);
                    }
                    if(t.equals("-")) {
                        MorseEncoder.playTone(false);
                    }
                }
            } catch (LineUnavailableException e) {
                Alert c = new Alert(Alert.AlertType.ERROR, "load text first.");
                c.show();
            } catch(InterruptedException e) {
                Alert c = new Alert(Alert.AlertType.ERROR, "interrupted");
                c.show();
            }
        }
    }
}
