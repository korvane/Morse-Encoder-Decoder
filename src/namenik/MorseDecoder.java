/*
 * Course: CSC1020
 * Morse Code Decoder
 * Name: Korvan Nameni
 * Last Updated: 10/28/2025
 */
package namenik;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.StringTokenizer;

/**
 * Utility class that builds and uses a MorseTree to decode files.
 */
public class MorseDecoder {

    private static MorseController controller;

    private MorseDecoder() { }

    public static void setController(MorseController ctrl) {
        controller = ctrl;
    }

    /**
     * loaddecoder
     * @param filePath filePath
     * @return return
     * @throws IOException IOException
     */
    public static MorseTree<Character> loadDecoder(Path filePath) throws IOException {
        MorseTree<Character> tree = new MorseTree<>();
        List<String> lines = Files.readAllLines(filePath, StandardCharsets.UTF_8);

        for (String line : lines) {
            if (line.isEmpty()) {
                continue;
            }

            char symbol;
            String code;

            if (line.startsWith("\\n")) {
                symbol = '\n';
                code = line.substring(2);
            } else {
                symbol = line.charAt(0);
                code = line.substring(1);
            }
            tree.add(symbol, code);
        }

        return tree;
    }

    /**
     * decode message
     * @param inputFile inputfile
     * @param tree tree
     * @return string
     * @throws IOException IOexception
     */
    public static String decodeMessage(File inputFile, MorseTree<Character> tree)
            throws IOException {
        String encoded = Files.readString(inputFile.toPath(), StandardCharsets.UTF_8);
        StringBuilder decoded = new StringBuilder();
        //List<String> invalidTokens = new ArrayList<>();
        StringTokenizer tokenizer = new StringTokenizer(encoded, " \t\r\n");

        while (tokenizer.hasMoreTokens()) {
            String token = tokenizer.nextToken();
            StringBuilder decodedToken = new StringBuilder();
            boolean invalidFound = false;

            for (char c : token.toCharArray()) {
                if (c != '.' && c != '-') {
                    invalidFound = true;
                    if (controller != null) {
                        controller.addError("Warning: skipping: " + c);
                    }
                }
            }

            if (!invalidFound) {
                try {
                    tree.decode(token).ifPresent(decodedToken::append);
                } catch (IllegalArgumentException e) {
                    // fallback, should not occur if token is valid
                }
            }

            decoded.append(decodedToken);
        }

        return decoded.toString();
    }
}