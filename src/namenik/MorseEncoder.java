/*
 * Course: CSC-1120
 * Lab 11 - Morse Code  Decoder
 * Name: Korvan Nameni
 * Last Updated: 11/11/25
 */
package namenik;



import javafx.scene.control.Alert;

import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.SourceDataLine;
import java.io.IOException;
import java.nio.file.Path;
import java.util.Scanner;

/**
 * Morse Encoder class
 */
public class MorseEncoder {
    private static final HashMap<Character, String> MAP = new HashMap<>();

    /**
     * load table
     * @param path path
     * @throws IOException IOException
     */
    public static void loadTable(Path path) throws IOException {
        try(Scanner s = new Scanner(path)) {
            while(s.hasNext()) {
                String temp = s.nextLine().toUpperCase();
                if(temp.charAt(1) == '.' || temp.charAt(1) == '-') {
                    MAP.put(temp.charAt(0), temp.substring(1));
                } else{
                    MAP.put('\n', temp.substring(2));
                }
            }
        } catch(IOException e) {
            throw new IOException();
        }
    }


    /**
     * EncodeMessage
     * @param message message
     * @return string
     */
    public static String encodeMessage(String message) {
        String ret = "";
        String alrt = "";
        System.out.println(MAP);
        for(int i = 0; i < message.length(); i++) {
            char k = Character.toUpperCase(message.charAt(i));

            if(MAP.get(k) == null) {
                alrt += "Warning: skipping: " + k +"\n";
            }
            ret += (MAP.get(k) == null ? "" : MAP.get(k)) + " ";
        }
        if(!alrt.isEmpty()) {
            Alert a = new Alert(Alert.AlertType.ERROR, alrt);
            a.show();
        }
        return ret.substring(0, ret.length()-1) + "\n";
    }
    /**
     * Plays a single tone of a morse code message
     * @param dot true if the tone should be a dot, false if it should be a dash
     * @throws LineUnavailableException thrown if the stream is not available to play
     * @throws InterruptedException ie
     */
    public static void playTone(boolean dot) throws LineUnavailableException, InterruptedException{
        final float frequency = 44100f;
        final int sampleSize = 8;
        final int dotLength = 50; // in milliseconds
        final int dashLength = 150; // in milliseconds
        final int millisecond = 1000;
        final int hertz = 880; // tone frequency. 440 = A
        final int volume = 127; // 0-100
        byte[] buf = new byte[1];
        AudioFormat af = new AudioFormat(frequency, sampleSize, 1, true, false);
        SourceDataLine sdl = AudioSystem.getSourceDataLine(af);
        sdl.open(af);
        sdl.start();
        final int mSecs = dot ? dotLength : dashLength;
        for (int i = 0; i < mSecs * frequency / millisecond; i++) {
            double angle = i / (frequency / hertz) * 2.0 * Math.PI;
            buf[0] = (byte) (Math.sin(angle) * volume);
            sdl.write(buf, 0, 1);
        }
        sdl.drain();
        sdl.stop();
        sdl.close();
    }


}
