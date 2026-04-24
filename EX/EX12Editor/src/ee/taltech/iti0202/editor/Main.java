package ee.taltech.iti0202.editor;

import ee.taltech.iti0202.editor.command.InsertCommand;
import ee.taltech.iti0202.editor.command.MacroCommand;
import ee.taltech.iti0202.editor.command.RemoveCommand;
import ee.taltech.iti0202.editor.command.ReplaceCommand;

public class Main {

    public static void main(String[] args) {
        // === 1. State pattern: Document lifecycle ===
        System.out.println("=== State: Document Lifecycle ===");

        TextEditor editor = new TextEditor();
        Document doc = editor.getDocument();

        System.out.println("State: " + doc.getState().getStateName());   // Draft
        System.out.println("Can edit: " + doc.getState().canEdit());     // true

        doc.review();
        System.out.println("State: " + doc.getState().getStateName());   // Review
        System.out.println("Can edit: " + doc.getState().canEdit());     // false

        doc.revertToDraft();
        System.out.println("State: " + doc.getState().getStateName());   // Draft (back from review)

        System.out.println();

        // === 2. Command pattern: Text editing with undo/redo ===
        System.out.println("=== Command: Text Editing ===");

        editor.executeCommand(new InsertCommand(doc, 0, "Hello World"));
        System.out.println("After insert: " + doc.getContent());         // Hello World

        editor.executeCommand(new ReplaceCommand(doc, 0, 5, "Hi"));
        System.out.println("After replace: " + doc.getContent());        // Hi World

        editor.undo();
        System.out.println("After undo: " + doc.getContent());           // Hello World

        editor.redo();
        System.out.println("After redo: " + doc.getContent());           // Hi World

        editor.executeCommand(new RemoveCommand(doc, 2, 3));
        System.out.println("After remove: " + doc.getContent());         // HiWorld

        System.out.println();

        // === 3. MacroCommand: Batch operations ===
        System.out.println("=== MacroCommand: Batch Operations ===");

        editor.undo();
        editor.undo();
        System.out.println("Reset to: " + doc.getContent());             // Hello World

        MacroCommand macro = new MacroCommand();
        macro.addCommand(new ReplaceCommand(doc, 6, 11, "Editor"));
        macro.addCommand(new InsertCommand(doc, 12, "!"));

        editor.executeCommand(macro);
        System.out.println("After macro: " + doc.getContent());          // Hello Editor!

        editor.undo();
        System.out.println("After macro undo: " + doc.getContent());     // Hello World

        System.out.println();

        // === 4. Pattern synergy: State blocks commands ===
        System.out.println("=== Synergy: State + Command ===");

        editor.executeCommand(new InsertCommand(doc, 11, "!"));
        System.out.println("Content: " + doc.getContent());              // Hello World!

        doc.review();
        InsertCommand blocked = new InsertCommand(doc, 0, "X");
        System.out.println("Can execute in Review: " + blocked.canExecute()); // false

        try {
            blocked.execute();
        } catch (IllegalStateException e) {
            System.out.println("Blocked: " + e.getMessage());
        }

        doc.publish();
        doc.archive();
        System.out.println("Final state: " + doc.getState().getStateName()); // Archived
        System.out.println("Content preserved: " + doc.getContent());        // Hello World!
    }
}
