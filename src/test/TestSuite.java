/*
 * Course: CSC-1120
 * Lab 11 - Morse Code  Decoder
 * Test Suite
 * Name: Korvan Nameni
 * Last Updated: 11/11/25
 */

package test;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TextArea;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;
import javafx.scene.input.KeyCombination;
import javafx.scene.layout.Pane;
import namenik.Controller;
import namenik.HashMap;
import namenik.MorseEncoder;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * Structural tests for the lab 11 implementations.
 */
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class TestSuite {

    @Nested
    @Order(1)
    @Tag("COMMIT1")
    @Tag("DONE11")
    @DisplayName("HashMap Structural tests")
    @TestMethodOrder(MethodOrderer.OrderAnnotation.class)
    @SuppressWarnings("rawtypes")
    class HashMapStructuralTests {
        private final Class<HashMap> hashMapClass = HashMap.class;

        @Nested
        @Order(1)
        @DisplayName("HashMap Class Structure")
        class HashMapClassStructure {
            @Test
            @Order(1)
            @DisplayName("HashMap is public and implements Map")
            void testClassModifiers() {
                int modifiers = hashMapClass.getModifiers();
                Assertions.assertTrue(Modifier.isPublic(modifiers), "HashMap must be public");
                Assertions.assertTrue(Map.class.isAssignableFrom(hashMapClass),
                        "HashMap should implement Map");
            }

            @Test
            @Order(2)
            @DisplayName("HashMap declares the expected type parameters")
            void testTypeParameters() {
                Assertions.assertEquals(2, hashMapClass.getTypeParameters().length,
                        "HashMap should declare two generic type parameters");
            }

            @Test
            @Order(3)
            @DisplayName("HashMap contains the expected fields")
            void testDeclaredFields() throws NoSuchFieldException {
                Field entriesField = hashMapClass.getDeclaredField("entries");
                Assertions.assertTrue(Modifier.isPrivate(entriesField.getModifiers()),
                        "entries should be private");
                Assertions.assertFalse(Modifier.isStatic(entriesField.getModifiers()),
                        "entries should not be static");
                Assertions.assertTrue(entriesField.getType().isArray(),
                        "entries should be an array");

                Field sizeField = hashMapClass.getDeclaredField("size");
                Assertions.assertTrue(Modifier.isPrivate(sizeField.getModifiers()),
                        "size should be private");
                Assertions.assertEquals(int.class, sizeField.getType(),
                        "size should store an int");
            }
        }

        @Nested
        @Order(2)
        @DisplayName("HashMap() Constructor Structure")
        class HashMapConstructorStructure {
            @Test
            @Order(1)
            @DisplayName("Public no-argument constructor exists")
            void testConstructor() throws NoSuchMethodException {
                Constructor<HashMap> constructor = hashMapClass.getConstructor();
                Assertions.assertTrue(Modifier.isPublic(constructor.getModifiers()),
                        "HashMap constructor should be public");
                Assertions.assertEquals(0, constructor.getParameterCount(),
                        "HashMap constructor should not take arguments");
            }
        }

        @Nested
        @Order(3)
        @DisplayName("size Method Structure")
        class SizeMethodStructure {
            @Test
            @Order(1)
            @DisplayName("size returns int and is public")
            void testSizeMethod() throws NoSuchMethodException {
                Method method = hashMapClass.getMethod("size");
                Assertions.assertEquals(int.class, method.getReturnType(),
                        "size should return int");
                Assertions.assertTrue(Modifier.isPublic(method.getModifiers()),
                        "size should be public");
                Assertions.assertFalse(Modifier.isStatic(method.getModifiers()),
                        "size should not be static");
            }
        }

        @Nested
        @Order(4)
        @DisplayName("isEmpty Method Structure")
        class IsEmptyMethodStructure {
            @Test
            @Order(1)
            @DisplayName("isEmpty returns boolean and is public")
            void testIsEmptyMethod() throws NoSuchMethodException {
                Method method = hashMapClass.getMethod("isEmpty");
                Assertions.assertEquals(boolean.class, method.getReturnType(),
                        "isEmpty should return boolean");
                Assertions.assertTrue(Modifier.isPublic(method.getModifiers()),
                        "isEmpty should be public");
                Assertions.assertFalse(Modifier.isStatic(method.getModifiers()),
                        "isEmpty should not be static");
            }
        }

        @Nested
        @Order(5)
        @DisplayName("containsKey Method Structure")
        class ContainsKeyMethodStructure {
            @Test
            @Order(1)
            @DisplayName("containsKey accepts Object and returns boolean")
            void testContainsKeyMethod() throws NoSuchMethodException {
                Method method = hashMapClass.getMethod("containsKey", Object.class);
                Assertions.assertEquals(boolean.class, method.getReturnType(),
                        "containsKey should return boolean");
                Assertions.assertTrue(Modifier.isPublic(method.getModifiers()),
                        "containsKey should be public");
            }
        }

        @Nested
        @Order(6)
        @DisplayName("containsValue Method Structure")
        class ContainsValueMethodStructure {
            @Test
            @Order(1)
            @DisplayName("containsValue accepts Object and returns boolean")
            void testContainsValueMethod() throws NoSuchMethodException {
                Method method = hashMapClass.getMethod("containsValue", Object.class);
                Assertions.assertEquals(boolean.class, method.getReturnType(),
                        "containsValue should return boolean");
                Assertions.assertTrue(Modifier.isPublic(method.getModifiers()),
                        "containsValue should be public");
            }
        }

        @Nested
        @Order(7)
        @DisplayName("get Method Structure")
        class GetMethodStructure {
            @Test
            @Order(1)
            @DisplayName("get accepts Object and returns Object")
            void testGetMethod() throws NoSuchMethodException {
                Method method = hashMapClass.getMethod("get", Object.class);
                Assertions.assertEquals(Object.class, method.getReturnType(),
                        "get should return Object due to type erasure");
                Assertions.assertTrue(Modifier.isPublic(method.getModifiers()),
                        "get should be public");
            }
        }

        @Nested
        @Order(8)
        @DisplayName("put Method Structure")
        class PutMethodStructure {
            @Test
            @Order(1)
            @DisplayName("put accepts two Objects and returns Object")
            void testPutMethod() throws NoSuchMethodException {
                Method method = hashMapClass.getMethod("put", Object.class, Object.class);
                Assertions.assertEquals(Object.class, method.getReturnType(),
                        "put should return Object due to type erasure");
                Assertions.assertTrue(Modifier.isPublic(method.getModifiers()),
                        "put should be public");
            }
        }

        @Nested
        @Order(9)
        @DisplayName("remove Method Structure")
        class RemoveMethodStructure {
            @Test
            @Order(1)
            @DisplayName("remove accepts Object and returns Object")
            void testRemoveMethod() throws NoSuchMethodException {
                Method method = hashMapClass.getMethod("remove", Object.class);
                Assertions.assertEquals(Object.class, method.getReturnType(),
                        "remove should return Object due to type erasure");
                Assertions.assertTrue(Modifier.isPublic(method.getModifiers()),
                        "remove should be public");
            }
        }

        @Nested
        @Order(10)
        @DisplayName("clear Method Structure")
        class ClearMethodStructure {
            @Test
            @Order(1)
            @DisplayName("clear returns void and is public")
            void testClearMethod() throws NoSuchMethodException {
                Method method = hashMapClass.getMethod("clear");
                Assertions.assertEquals(void.class, method.getReturnType(),
                        "clear should return void");
                Assertions.assertTrue(Modifier.isPublic(method.getModifiers()),
                        "clear should be public");
            }
        }

        @Nested
        @Order(15)
        @DisplayName("HashMapEntry Class Structure")
        class HashMapEntryClassStructure {
            @Test
            @Order(1)
            @DisplayName("HashMapEntry is private static and implements Map.Entry")
            void testEntryClass() {
                Class<?> entryClass = locateEntryClass();
                Assertions.assertNotNull(entryClass);
                int modifiers = entryClass.getModifiers();
                Assertions.assertTrue(Modifier.isPrivate(modifiers),
                        "HashMapEntry should be private");
                Assertions.assertTrue(Modifier.isStatic(modifiers),
                        "HashMapEntry should be static");
                Assertions.assertTrue(Map.Entry.class.isAssignableFrom(entryClass),
                        "HashMapEntry should implement Map.Entry");
            }

            @Test
            @Order(2)
            @DisplayName("HashMapEntry fields are correctly declared")
            void testEntryFields() throws NoSuchFieldException {
                Class<?> entryClass = locateEntryClass();
                Assertions.assertNotNull(entryClass);
                Field keyField = entryClass.getDeclaredField("key");
                Assertions.assertTrue(Modifier.isPrivate(keyField.getModifiers()),
                        "key should be private");
                Assertions.assertTrue(Modifier.isFinal(keyField.getModifiers()),
                        "key should be final");

                Field valueField = entryClass.getDeclaredField("value");
                Assertions.assertTrue(Modifier.isPrivate(valueField.getModifiers()),
                        "value should be private");
                Assertions.assertFalse(Modifier.isFinal(valueField.getModifiers()),
                        "value should not be final");
            }
        }

        @Nested
        @Order(16)
        @DisplayName("HashMapEntry Constructor Structure")
        class HashMapEntryConstructorStructure {
            @Test
            @Order(1)
            @DisplayName("Constructor is private with two parameters")
            void testEntryConstructor() throws NoSuchMethodException {
                Class<?> entryClass = locateEntryClass();
                Assertions.assertNotNull(entryClass);
                Constructor<?> constructor =
                        entryClass.getDeclaredConstructor(Object.class, Object.class);
                Assertions.assertTrue(Modifier.isPrivate(constructor.getModifiers()),
                        "HashMapEntry constructor should be private");
                Assertions.assertEquals(2, constructor.getParameterCount(),
                        "HashMapEntry constructor should accept two arguments");
            }
        }

        @Nested
        @Order(17)
        @DisplayName("HashMapEntry getKey Method Structure")
        class HashMapEntryGetKeyStructure {
            @Test
            @Order(1)
            @DisplayName("getKey method signature")
            void testGetKey() throws NoSuchMethodException {
                Method method = Objects.requireNonNull(locateEntryClass())
                        .getDeclaredMethod("getKey");
                Assertions.assertEquals(Object.class, method.getReturnType(),
                        "getKey should return Object due to type erasure");
                Assertions.assertTrue(Modifier.isPublic(method.getModifiers()),
                        "getKey should be public");
                Assertions.assertFalse(Modifier.isStatic(method.getModifiers()),
                        "getKey should not be static");
                Assertions.assertEquals(0, method.getParameterCount(),
                        "getKey should not accept parameters");
            }
        }

        @Nested
        @Order(18)
        @DisplayName("HashMapEntry getValue Method Structure")
        class HashMapEntryGetValueStructure {
            @Test
            @Order(1)
            @DisplayName("getValue method signature")
            void testGetValue() throws NoSuchMethodException {
                Method method = Objects.requireNonNull(locateEntryClass())
                        .getDeclaredMethod("getValue");
                Assertions.assertEquals(Object.class, method.getReturnType(),
                        "getValue should return Object due to type erasure");
                Assertions.assertTrue(Modifier.isPublic(method.getModifiers()),
                        "getValue should be public");
                Assertions.assertFalse(Modifier.isStatic(method.getModifiers()),
                        "getValue should not be static");
                Assertions.assertEquals(0, method.getParameterCount(),
                        "getValue should not accept parameters");
            }
        }

        @Nested
        @Order(19)
        @DisplayName("HashMapEntry setValue Method Structure")
        class HashMapEntrySetValueStructure {
            @Test
            @Order(1)
            @DisplayName("setValue method signature")
            void testSetValue() throws NoSuchMethodException {
                Method method = Objects.requireNonNull(locateEntryClass())
                        .getDeclaredMethod("setValue", Object.class);
                Assertions.assertEquals(Object.class, method.getReturnType(),
                        "setValue should return Object due to type erasure");
                Assertions.assertTrue(Modifier.isPublic(method.getModifiers()),
                        "setValue should be public");
                Assertions.assertFalse(Modifier.isStatic(method.getModifiers()),
                        "setValue should not be static");
                Assertions.assertEquals(1, method.getParameterCount(),
                        "setValue should accept one parameter");
                Assertions.assertEquals(Object.class, method.getParameterTypes()[0],
                        "setValue should accept an Object parameter");
            }
        }

        private Class<?> locateEntryClass() {
            for (Class<?> nested : hashMapClass.getDeclaredClasses()) {
                if ("HashMapEntry".equals(nested.getSimpleName())) {
                    return nested;
                }
            }
            Assertions.fail("HashMapEntry class not found");
            return null;
        }
    }

    @Nested
    @Order(2)
    @Tag("COMMIT1")
    @Tag("DONE11")
    @DisplayName("MorseEncoder Structural tests")
    @TestMethodOrder(MethodOrderer.OrderAnnotation.class)
    class MorseEncoderStructuralTests {
        private final Class<MorseEncoder> encoderClass = MorseEncoder.class;

        @Nested
        @Order(1)
        @DisplayName("MorseEncoder Class Structure")
        class MorseEncoderClassStructure {
            @Test
            @Order(1)
            @DisplayName("MorseEncoder is public with private static final MAP field")
            void testClassAndField() throws NoSuchFieldException {
                int modifiers = encoderClass.getModifiers();
                Assertions.assertTrue(Modifier.isPublic(modifiers),
                        "MorseEncoder should be public");
                Field field = encoderClass.getDeclaredField("MAP");
                Assertions.assertTrue(Modifier.isPrivate(field.getModifiers()),
                        "MAP should be private");
                Assertions.assertTrue(Modifier.isStatic(field.getModifiers()),
                        "MAP should be static");
                Assertions.assertTrue(Modifier.isFinal(field.getModifiers()),
                        "MAP should be final");
                Assertions.assertEquals(HashMap.class, field.getType(),
                        "MAP should be a HashMap");
            }
        }

        @Nested
        @Order(2)
        @DisplayName("loadTable Method Structure")
        class LoadTableMethodStructure {
            @Test
            @Order(1)
            @DisplayName("loadTable is public static and returns void")
            void testLoadTableMethod() throws NoSuchMethodException {
                Method method = encoderClass.getMethod("loadTable", java.nio.file.Path.class);
                Assertions.assertEquals(void.class, method.getReturnType(),
                        "loadTable should return void");
                Assertions.assertTrue(Modifier.isPublic(method.getModifiers()),
                        "loadTable should be public");
                Assertions.assertTrue(Modifier.isStatic(method.getModifiers()),
                        "loadTable should be static");
            }
        }

        @Nested
        @Order(3)
        @DisplayName("encodeMessage Method Structure")
        class EncodeMessageMethodStructure {
            @Test
            @Order(1)
            @DisplayName("encodeMessage is public static and returns String")
            void testEncodeMessageMethod() throws NoSuchMethodException {
                Method method = encoderClass.getMethod("encodeMessage", String.class);
                Assertions.assertEquals(String.class, method.getReturnType(),
                        "encodeMessage should return String");
                Assertions.assertTrue(Modifier.isPublic(method.getModifiers()),
                        "encodeMessage should be public");
                Assertions.assertTrue(Modifier.isStatic(method.getModifiers()),
                        "encodeMessage should be static");
            }
        }

        @Nested
        @Order(4)
        @DisplayName("playTone Method Structure")
        class PlayToneMethodStructure {
            @Test
            @Order(1)
            @DisplayName("playTone is public static and returns void")
            void testPlayToneMethod() throws NoSuchMethodException {
                Method method = encoderClass.getMethod("playTone", boolean.class);
                Assertions.assertEquals(void.class, method.getReturnType(),
                        "playTone should return void");
                Assertions.assertTrue(Modifier.isPublic(method.getModifiers()),
                        "playTone should be public");
                Assertions.assertTrue(Modifier.isStatic(method.getModifiers()),
                        "playTone should be static");
            }
        }
    }

    @Nested
    @Order(3)
    @Tag("COMMIT2")
    @Tag("DONE11")
    @DisplayName("Controller Structural tests")
    @TestMethodOrder(MethodOrderer.OrderAnnotation.class)
    class ControllerStructuralTests {
        private final Class<Controller> controllerClass = Controller.class;

        @Nested
        @Order(1)
        @DisplayName("Controller Class Structure")
        class ControllerClassStructure {
            @Test
            @Order(1)
            @DisplayName("Controller is public")
            void testControllerClassModifiers() {
                int modifiers = controllerClass.getModifiers();
                Assertions.assertTrue(Modifier.isPublic(modifiers),
                        "Controller should be public");
            }
        }

        @Nested
        @Order(2)
        @DisplayName("open Method Structure")
        class OpenMethodStructure {
            @Test
            @Order(1)
            @DisplayName("open method is private void with @FXML")
            void testOpenMethod() throws NoSuchMethodException {
                Method method = controllerClass.getDeclaredMethod("open");
                Assertions.assertEquals(void.class, method.getReturnType(),
                        "open should return void");
                Assertions.assertTrue(Modifier.isPrivate(method.getModifiers()),
                        "open should be private");
                Assertions.assertFalse(Modifier.isStatic(method.getModifiers()),
                        "open should not be static");
                Assertions.assertEquals(0, method.getParameterCount(),
                        "open should not accept parameters");
                Assertions.assertNotNull(method.getAnnotation(FXML.class),
                        "open should be annotated with @FXML");
            }
        }

        @Nested
        @Order(3)
        @DisplayName("save Method Structure")
        class SaveMethodStructure {
            @Test
            @Order(1)
            @DisplayName("save method is private void with @FXML")
            void testSaveMethod() throws NoSuchMethodException {
                Method method = controllerClass.getDeclaredMethod("save");
                Assertions.assertEquals(void.class, method.getReturnType(),
                        "save should return void");
                Assertions.assertTrue(Modifier.isPrivate(method.getModifiers()),
                        "save should be private");
                Assertions.assertFalse(Modifier.isStatic(method.getModifiers()),
                        "save should not be static");
                Assertions.assertEquals(0, method.getParameterCount(),
                        "save should not accept parameters");
                Assertions.assertNotNull(method.getAnnotation(FXML.class),
                        "save should be annotated with @FXML");
            }
        }

        @Nested
        @Order(4)
        @DisplayName("play Method Structure")
        class PlayMethodStructure {
            @Test
            @Order(1)
            @DisplayName("play method is private void with @FXML")
            void testPlayMethod() throws NoSuchMethodException {
                Method method = controllerClass.getDeclaredMethod("play");
                Assertions.assertEquals(void.class, method.getReturnType(),
                        "play should return void");
                Assertions.assertTrue(Modifier.isPrivate(method.getModifiers()),
                        "play should be private");
                Assertions.assertFalse(Modifier.isStatic(method.getModifiers()),
                        "play should not be static");
                Assertions.assertEquals(0, method.getParameterCount(),
                        "play should not accept parameters");
                Assertions.assertNotNull(method.getAnnotation(FXML.class),
                        "play should be annotated with @FXML");
            }
        }

        @Nested
        @Order(5)
        @DisplayName("quit Method Structure")
        class QuitMethodStructure {
            @Test
            @Order(1)
            @DisplayName("quit method is private void with @FXML")
            void testQuitMethod() throws NoSuchMethodException {
                Method method = controllerClass.getDeclaredMethod("quit");
                Assertions.assertEquals(void.class, method.getReturnType(),
                        "quit should return void");
                Assertions.assertTrue(Modifier.isPrivate(method.getModifiers()),
                        "quit should be private");
                Assertions.assertFalse(Modifier.isStatic(method.getModifiers()),
                        "quit should not be static");
                Assertions.assertEquals(0, method.getParameterCount(),
                        "quit should not accept parameters");
                Assertions.assertNotNull(method.getAnnotation(FXML.class),
                        "quit should be annotated with @FXML");
            }
        }

        @Nested
        @Order(6)
        @DisplayName("clear Method Structure")
        class ClearMethodStructure {
            @Test
            @Order(1)
            @DisplayName("clear method is private void with @FXML")
            void testClearMethod() throws NoSuchMethodException {
                Method method = controllerClass.getDeclaredMethod("clear");
                Assertions.assertEquals(void.class, method.getReturnType(),
                        "clear should return void");
                Assertions.assertTrue(Modifier.isPrivate(method.getModifiers()),
                        "clear should be private");
                Assertions.assertFalse(Modifier.isStatic(method.getModifiers()),
                        "clear should not be static");
                Assertions.assertEquals(0, method.getParameterCount(),
                        "clear should not accept parameters");
                Assertions.assertNotNull(method.getAnnotation(FXML.class),
                        "clear should be annotated with @FXML");
            }
        }

        @Nested
        @Order(7)
        @DisplayName("about Method Structure")
        class AboutMethodStructure {
            @Test
            @Order(1)
            @DisplayName("about method is private void with @FXML")
            void testAboutMethod() throws NoSuchMethodException {
                Method method = controllerClass.getDeclaredMethod("about");
                Assertions.assertEquals(void.class, method.getReturnType(),
                        "about should return void");
                Assertions.assertTrue(Modifier.isPrivate(method.getModifiers()),
                        "about should be private");
                Assertions.assertFalse(Modifier.isStatic(method.getModifiers()),
                        "about should not be static");
                Assertions.assertEquals(0, method.getParameterCount(),
                        "about should not accept parameters");
                Assertions.assertNotNull(method.getAnnotation(FXML.class),
                        "about should be annotated with @FXML");
            }
        }
    }

    @Nested
    @Order(4)
    @Tag("COMMIT2")
    @Tag("DONE11")
    @DisplayName("FXML Component Structure tests")
    @TestMethodOrder(MethodOrderer.OrderAnnotation.class)
    class FxmlComponentStructuralTests {
        private static final Object TOOLKIT_LOCK = new Object();
        private static boolean toolkitInitialized;
        private static Parent root;

        @BeforeAll
        public static void constructPath() throws IOException {
            ensureToolkitInitialized();
            URL fxml = MorseEncoder.class.getResource("morseencoder.fxml");
            Assertions.assertNotNull(fxml,
                    "FXML resource morseencoder.fxml not found next to MorseEncoder class");
            FXMLLoader loader = new FXMLLoader(fxml);
            root = loader.load();
        }

        private static void ensureToolkitInitialized() {
            synchronized (TOOLKIT_LOCK) {
                if (!toolkitInitialized) {
                    try {
                        Platform.startup(() -> {
                            // No-op
                        });
                    } catch (IllegalStateException exception) {
                        // Toolkit already initialized.
                    }
                    toolkitInitialized = true;
                }
            }
        }

        @Nested
        @Order(1)
        @DisplayName("Root Layout Structure")
        class RootLayoutStructure {
            @Test
            @Order(1)
            @DisplayName("FXML root contains MenuBar and TextAreas")
            void testRootLayout() {
                MenuBar menuBar = findMenuBar(root);
                Assertions.assertNotNull(menuBar, "Parent should contain a MenuBar child");

                int textAreaCount = 0;
                for (Node child : ((Pane) root).getChildren()) {
                    if (child instanceof TextArea) {
                        textAreaCount++;
                    }
                }

                Assertions.assertEquals(2, textAreaCount,
                        "VBox should contain two TextArea children");
            }
        }

        @Nested
        @Order(2)
        @DisplayName("Menu Structure")
        class MenuStructure {
            @Test
            @Order(1)
            @DisplayName("MenuBar declares expected menus and menu items with accelerators")
            void testMenuStructure() {
                MenuBar menuBar = findMenuBar(root);
                Assertions.assertNotNull(menuBar, "Parent should contain a MenuBar child");

                List<Menu> menus = menuBar.getMenus();
                Assertions.assertEquals(3, menus.size(),
                        "MenuBar should declare three Menu elements");

                Menu fileMenu = findMenu(menuBar, "File");
                Assertions.assertNotNull(fileMenu, "MenuBar should include a File menu");
                assertMenuItem(fileMenu, "Open", metaCombination(KeyCode.O));
                assertMenuItem(fileMenu, "Save", metaCombination(KeyCode.S));
                assertMenuItem(fileMenu, "Play", metaCombination(KeyCode.P));
                assertMenuItem(fileMenu, "Quit", metaCombination(KeyCode.Q));

                Menu editMenu = findMenu(menuBar, "Edit");
                Assertions.assertNotNull(editMenu, "MenuBar should include an Edit menu");
                assertMenuItem(editMenu, "Clear", metaCombination(KeyCode.DELETE));

                Menu helpMenu = findMenu(menuBar, "Help");
                Assertions.assertNotNull(helpMenu, "MenuBar should include a Help menu");
                assertMenuItem(helpMenu, "About", metaCombination(KeyCode.H));
            }
        }

        @Nested
        @Order(3)
        @DisplayName("TextArea Structure")
        class TextAreaStructure {
            @Test
            @Order(1)
            @DisplayName("FXML declares two non-editable TextArea components")
            void testTextAreaCount() {
                List<TextArea> textAreas = new ArrayList<>();
                for (Node child : ((Pane) root).getChildren()) {
                    if (child instanceof TextArea) {
                        textAreas.add((TextArea) child);
                    }
                }

                Assertions.assertEquals(2, textAreas.size(),
                        "FXML should declare two TextArea components");
                for (TextArea textArea : textAreas) {
                    Assertions.assertFalse(textArea.isEditable(),
                            "TextArea components should not be editable");
                }
            }
        }

        private MenuBar findMenuBar(Parent root) {
            for (Node child : ((Pane) root).getChildren()) {
                if (child instanceof MenuBar) {
                    return (MenuBar) child;
                }
            }
            return null;
        }

        private Menu findMenu(MenuBar menuBar, String text) {
            for (Menu menu : menuBar.getMenus()) {
                if (text.equals(menu.getText())) {
                    return menu;
                }
            }
            return null;
        }

        private void assertMenuItem(Menu menu, String text, KeyCodeCombination combination) {
            MenuItem target = null;
            for (MenuItem item : menu.getItems()) {
                if (text.equals(item.getText())) {
                    target = item;
                    break;
                }
            }
            Assertions.assertNotNull(target, "Menu " + menu.getText() +
                    " should contain a " + text + " item");
            KeyCombination accelerator = target.getAccelerator();
            Assertions.assertNotNull(accelerator, text +
                    " menu item should define an accelerator");
            Assertions.assertEquals(combination, accelerator,
                    text + " menu item should use the expected accelerator");
        }

        private KeyCodeCombination metaCombination(KeyCode keyCode) {
            return new KeyCodeCombination(keyCode, KeyCombination.META_DOWN);
        }
    }

    @Nested
    @Order(5)
    @Tag("COMMIT3")
    @Tag("DONE11")
    @DisplayName("HashMap Functional tests")
    @TestMethodOrder(MethodOrderer.OrderAnnotation.class)
    class HashMapFunctionalTests {
        @Nested
        @Order(1)
        @DisplayName("Empty Map State")
        @SuppressWarnings("MismatchedQueryAndUpdateOfCollection")
        class EmptyStateTests {
            @Test
            @Order(1)
            @DisplayName("New map reports size zero and is empty")
            void testNewMapEmpty() {
                HashMap<String, Integer> map = new HashMap<>();
                Assertions.assertEquals(0, map.size(), "New map should report size zero");
                Assertions.assertTrue(map.isEmpty(), "New map should be empty");
            }
        }

        @Nested
        @Order(2)
        @DisplayName("Put Operations")
        class PutOperationTests {
            @Test
            @Order(1)
            @DisplayName("Adding a new entry increases size and returns null")
            void testPutInsertsNewEntry() {
                HashMap<String, Integer> map = new HashMap<>();
                Integer previous = map.put("hello", 1);
                Assertions.assertNull(previous, "First insertion should return null");
                Assertions.assertEquals(1, map.size(), "Size should increase after insertion");
                Assertions.assertEquals(Integer.valueOf(1), map.get("hello"),
                        "Inserted value should be retrievable by key");
                Assertions.assertFalse(map.isEmpty(), "Map should not be empty after insertion");
            }

            @Test
            @Order(2)
            @DisplayName("Updating an existing entry returns the old value and maintains size")
            void testPutUpdatesExistingEntry() {
                final int value1 = 5;
                final int value2 = 10;
                HashMap<String, Integer> map = new HashMap<>();
                map.put("greeting", value1);
                Integer previous = map.put("greeting", value2);
                Assertions.assertEquals(Integer.valueOf(value1), previous,
                        "Updating an existing key should return the old value");
                Assertions.assertEquals(1, map.size(),
                        "Updating should not increase the number of entries");
                Assertions.assertEquals(Integer.valueOf(value2), map.get("greeting"),
                        "Updated value should be visible when retrieving by key");
            }
        }

        @Nested
        @Order(3)
        @DisplayName("Query Operations")
        class QueryOperationTests {
            @Test
            @Order(1)
            @DisplayName("containsKey reflects presence and absence of keys")
            void testContainsKeyBehavior() {
                HashMap<CollisionKey, String> map = new HashMap<>();
                CollisionKey stored = new CollisionKey("stored");
                CollisionKey missing = new CollisionKey("missing");
                map.put(stored, "value");
                Assertions.assertTrue(map.containsKey(stored),
                        "Map should report the stored key as present");
                Assertions.assertFalse(map.containsKey(missing),
                        "Map should report a different key with same hash as absent");
                Assertions.assertEquals("value", map.get(stored),
                        "get should retrieve the stored value");
                Assertions.assertNull(map.get(missing),
                        "get should return null for a missing key");
            }

            @Test
            @Order(2)
            @DisplayName("containsValue finds stored values")
            void testContainsValue() {
                HashMap<String, String> map = new HashMap<>();
                map.put("first", "alpha");
                map.put("second", "beta");
                Assertions.assertTrue(map.containsValue("alpha"),
                        "Map should contain inserted value alpha");
                Assertions.assertTrue(map.containsValue("beta"),
                        "Map should contain inserted value beta");
                Assertions.assertFalse(map.containsValue("gamma"),
                        "Map should not contain value gamma");
            }
        }

        @Nested
        @Order(4)
        @DisplayName("Removal Operations")
        class RemovalOperationTests {
            @Test
            @Order(1)
            @DisplayName("remove returns removed value and decreases size")

            void testRemoveExistingEntry() {
                HashMap<String, Integer> map = new HashMap<>();
                map.put("farewell", 4);

                Integer removed = map.remove("farewell");
                Assertions.assertEquals(Integer.valueOf(4), removed,
                        "remove should return the removed value");
                Assertions.assertEquals(0, map.size(),
                        "Size should decrease after removal");
                Assertions.assertTrue(map.isEmpty(),
                        "Map should be empty after removing the only entry");
                //noinspection RedundantOperationOnEmptyContainer
                Assertions.assertNull(map.get("farewell"),
                        "Removed key should no longer resolve to a value");
            }
        }

        @Nested
        @Order(5)
        @DisplayName("Clear Operation")
        @SuppressWarnings("ConstantConditions")
        class ClearOperationTests {
            @Test
            @Order(1)
            @DisplayName("clear removes all entries and resets size")
            void testClearEmptiesMap() {
                HashMap<String, Integer> map = new HashMap<>();
                map.put("one", 1);
                map.put("two", 2);
                map.clear();
                Assertions.assertEquals(0, map.size(),
                        "Size should be zero after clear");
                Assertions.assertTrue(map.isEmpty(),
                        "Map should report empty after clear");
                Assertions.assertFalse(map.containsKey("one"),
                        "Cleared map should not contain former keys");
                Assertions.assertFalse(map.containsValue(2),
                        "Cleared map should not contain former values");
            }
        }

        record CollisionKey(String value) {
            @Override
            public int hashCode() {
                return 4;
            }

            @Override
            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj == null || getClass() != obj.getClass()) {
                    return false;
                }
                CollisionKey other = (CollisionKey) obj;
                return value.equals(other.value);
            }

            @Override
            public String toString() {
                return value;
            }
        }
    }

    @Nested
    @Order(6)
    @Tag("COMMIT4")
    @Tag("DONE11")
    @DisplayName("MorseEncoder Functional tests")
    @TestMethodOrder(MethodOrderer.OrderAnnotation.class)
    class MorseEncoderFunctionalTests {
        @Nested
        @Order(1)
        @DisplayName("loadTable Functionality")
        class LoadTableFunctionality {
            @Test
            @Order(1)
            @DisplayName("loadTable populates Morse map from file content")
            void testLoadTablePopulatesMap() throws Exception {
                Path table = createMappingFile();
                try {
                    resetEncoderMap();
                    MorseEncoder.loadTable(table);
                    HashMap<Character, String> map = accessEncoderMap();

                    Assertions.assertEquals(4, currentSize(map),
                            "loadTable should populate all mappings from the file");
                    Assertions.assertEquals(".-", findValue(map, 'A'),
                            "Mapping for 'A' should match the table entry");
                    Assertions.assertEquals("-...", findValue(map, 'B'),
                            "Mapping for 'B' should match the table entry");
                    Assertions.assertEquals(".-...", findValue(map, ' '),
                            "Mapping for space should match the table entry");
                    Assertions.assertEquals(".-.-", findValue(map, '\n'),
                            "Mapping for newline should match the table entry");
                } finally {
                    Files.deleteIfExists(table);
                }
            }
        }

        @Nested
        @Order(2)
        @DisplayName("encodeMessage Functionality")
        class EncodeMessageFunctionality {
            @Test
            @Order(1)
            @DisplayName("encodeMessage converts plain text into Morse sequences")
            void testEncodeMessageProducesMorse() throws Exception {
                Path table = createMappingFile();
                try {
                    resetEncoderMap();
                    MorseEncoder.loadTable(table);

                    String encoded = MorseEncoder.encodeMessage("A B\n");
                    Assertions.assertEquals(".- .-... -... .-.-\n", encoded,
                            "encodeMessage should convert each character using the loaded table");
                } finally {
                    Files.deleteIfExists(table);
                }
            }
        }

        private Path createMappingFile() throws IOException {
            Path table = Files.createTempFile("morse-table", ".txt");
            List<String> lines = List.of("A.-", "B-...", " .-...", "\\n.-.-");
            Files.write(table, lines);
            return table;
        }

        @SuppressWarnings("unchecked")
        private HashMap<Character, String> accessEncoderMap()
                throws NoSuchFieldException, IllegalAccessException {
            Field field = MorseEncoder.class.getDeclaredField("MAP");
            field.setAccessible(true);
            return (HashMap<Character, String>) field.get(null);
        }

        private void resetEncoderMap() throws Exception {
            HashMap<Character, String> map = accessEncoderMap();
            if(map != null)
                map.clear();
            Field sizeField = HashMap.class.getDeclaredField("size");
            sizeField.setAccessible(true);
            sizeField.setInt(map, 0);
        }

        private int currentSize(HashMap<Character, String> map)
                throws NoSuchFieldException, IllegalAccessException {
            Field sizeField = HashMap.class.getDeclaredField("size");
            sizeField.setAccessible(true);
            return sizeField.getInt(map);
        }

        @SuppressWarnings("unchecked")
        private String findValue(HashMap<Character, String> map, char key)
                throws NoSuchFieldException, IllegalAccessException {
            Field entriesField = HashMap.class.getDeclaredField("entries");
            entriesField.setAccessible(true);
            List<Map.Entry<Character, String>>[] buckets =
                    (List<Map.Entry<Character, String>>[]) entriesField.get(map);
            if (buckets == null) {
                return null;
            }
            for (List<Map.Entry<Character, String>> bucket : buckets) {
                if (bucket != null) {
                    for (Map.Entry<Character, String> entry : bucket) {
                        Character candidate = entry.getKey();
                        if (candidate != null) {
                            if (candidate == key) {
                                String value = entry.getValue();
                                if (value != null) {
                                    return value;
                                }
                            }
                        }
                    }
                }
            }
            return null;
        }
    }
}
