package ee.taltech.iti0202.editor.command;

import ee.taltech.iti0202.editor.Document;

/**
 * Replace command - replaces text in a specific range with new text.
 */
public class ReplaceCommand implements Command {
    Document document;
    int start;
    int end;
    String newText;
    String oldText;
    boolean executed = false;

    /**
     * Constructor for ReplaceCommand.
     *
     * @param document the document to replace text in
     * @param start    the start position (inclusive)
     * @param end      the end position (exclusive)
     * @param newText  the new text to insert
     */
    public ReplaceCommand(Document document, int start, int end, String newText) {
        this.document = document;
        this.start = start;
        this.end = end;
        this.newText = newText;
    }

    @Override
    public void execute() {
        if (!canExecute()) {
            throw new IllegalStateException();
        }

        oldText = document.getContent().substring(start, end);

        document.replace(start, end, newText);

        executed = true;
    }

    @Override
    public void undo() {
        if (!canExecute() || !executed) {
            throw new IllegalStateException();
        }
        document.replace(start, newText.length() + start, oldText);
    }

    @Override
    public boolean canExecute() {
        return document.getState().canEdit();
    }
}
