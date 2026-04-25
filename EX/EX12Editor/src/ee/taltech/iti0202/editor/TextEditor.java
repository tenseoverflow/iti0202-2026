package ee.taltech.iti0202.editor;

import ee.taltech.iti0202.editor.command.Command;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * TextEditor class that manages a document and command history.
 * Provides undo/redo functionality using the Command pattern.
 */
public class TextEditor {
    private final Document document;
    private final Deque<Command> undoStack;
    private final Deque<Command> redoStack;

    /**
     * Constructor for TextEditor.
     */
    public TextEditor() {
        this.document = new Document();
        this.undoStack = new ArrayDeque<>();
        this.redoStack = new ArrayDeque<>();
    }

    /**
     * Gets the document being edited.
     *
     * @return the document
     */
    public Document getDocument() {
        return document;
    }

    /**
     * Executes a command.
     *
     * @param command the command to execute
     */
    public void executeCommand(Command command) {
        command.execute();
        undoStack.push(command);
        redoStack.clear();
    }

    /**
     * Undoes the last command.
     *
     * @throws IllegalStateException if there are no commands to undo
     */
    public void undo() {
        if (undoStack.isEmpty()) {
            throw new IllegalStateException();
        }

        var undo = undoStack.pop();

        redoStack.push(undo);

        undo.undo();
    }

    /**
     * Redoes the last undone command.
     *
     * @throws IllegalStateException if there are no commands to redo
     */
    public void redo() {
        if (redoStack.isEmpty()) {
            throw new IllegalStateException();
        }

        var redoCom = redoStack.pop();

        undoStack.push(redoCom);

        redoCom.execute();
    }

    /**
     * Checks if undo is available.
     *
     * @return true if there are commands to undo
     */
    public boolean canUndo() {
        return !undoStack.isEmpty();
    }

    /**
     * Checks if redo is available.
     *
     * @return true if there are commands to redo
     */
    public boolean canRedo() {
        return !redoStack.isEmpty();
    }
}
