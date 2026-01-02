/*
 * Course: CSC1020
 * Morse Code Decoder
 * Name: Korvan Nameni
 * Last Updated: 10/28/2025
 */
package namenik;

import java.util.List;
import java.util.Optional;
import java.util.ArrayList;

/**
 * MoseTree
 * @param <T> generic
 */
public class MorseTree<T> {

    /** The root of the Morse tree */
    private final Node root;

    /**
     * Private static inner Node class representing each tree node.
     */
    private static class Node {
        private Object symbol;
        private Node left;
        private Node right;

        private Node() {
            this.symbol = null;
            this.left = null;
            this.right = null;
        }
    }

    /** Constructs an empty MorseTree. */
    public MorseTree() {
        this.root = new Node();
    }

    /**
     * Adds a symbol to the Morse tree following the given code path.
     *
     * @param symbol the symbol to add
     * @param code   the Morse code (dots and dashes)
     * @throws IllegalArgumentException if the code contains invalid characters
     */
    public void add(T symbol, String code) {
        if (code == null || code.isEmpty()) {
            throw new IllegalArgumentException("Code cannot be empty");
        }

        Node current = root;
        for (char c : code.toCharArray()) {
            switch (c) {
                case '.' -> {
                    if (current.left == null) {
                        current.left = new Node();
                    }
                    current = current.left;
                }
                case '-' -> {
                    if (current.right == null) {
                        current.right = new Node();
                    }
                    current = current.right;
                }
                default -> throw new IllegalArgumentException("Invalid Morse character: " + c);
            }
        }
        current.symbol = symbol;
    }

    /**
     * Decodes a single Morse code sequence into its symbol.
     *
     * @param code Morse code sequence (e.g. ".-", "-..")
     * @return Optional containing the symbol, or empty if missing
     * @throws IllegalArgumentException if code contains invalid characters
     */
    public Optional<T> decode(String code) {
        if (code == null || code.isEmpty()) {
            return Optional.empty();
        }

        Node current = root;
        for (char c : code.toCharArray()) {
            switch (c) {
                case '.' -> {
                    if (current.left == null) {
                        return Optional.empty();
                    }
                    current = current.left;
                }
                case '-' -> {
                    if (current.right == null) {
                        return Optional.empty();
                    }
                    current = current.right;
                }
                default -> throw new IllegalArgumentException("Invalid Morse character: " + c);
            }
        }

        if (current.symbol == null) {
            return Optional.empty();
        }
        @SuppressWarnings("unchecked")
        T symbol = (T) current.symbol;
        return Optional.of(symbol);
    }

    /**
     * Returns a string representation of the MorseTree.
     * Each line contains the symbol and its Morse code, sorted by code path.
     *
     * @return string listing all symbol-code pairs
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        List<Entry> entries = new ArrayList<>();
        collect(root, "", entries);

        // Sort entries: '.' before '-', shorter codes first
        entries.sort((a, b) -> {
            String ac = a.code;
            String bc = b.code;
            int min = Math.min(ac.length(), bc.length());
            for (int i = 0; i < min; i++) {
                if (ac.charAt(i) != bc.charAt(i)) {
                    return ac.charAt(i) == '.' ? -1 : 1;
                }
            }
            return Integer.compare(ac.length(), bc.length());
        });

        for (Entry e : entries) {
            String display = (e.symbol.equals('\n')) ? "\\n" : e.symbol.toString();
            sb.append(String.format("%-4s%s%n", display, e.code));
        }
        return sb.toString();
    }

    /** Helper record for building string representation. */
    private class Entry {
        private T symbol;
        private String code;
        Entry(T s, String c) {
            symbol = s;
            code = c;
        }
    }

    /**
     * Recursive traversal helper.
     * @param node node
     * @param path path
     * @param entries entries
     */
    private void collect(Node node, String path, List<Entry> entries) {
        if (node != null) {

            if (node.symbol != null) {
                @SuppressWarnings("unchecked")
                T s = (T) node.symbol;
                entries.add(new Entry(s, path));
            }
            collect(node.left, path + ".", entries);
            collect(node.right, path + "-", entries);
        }
    }
}