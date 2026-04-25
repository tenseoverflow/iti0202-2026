package ee.taltech.iti0202.editor.command;

import ee.taltech.iti0202.editor.Document;

/**
 * Remove command - removes text from a specific range.
 */
public class RemoveCommand implements Command {
    Document document;
    int start;
    int end;
    String previousValue;
    boolean executed = false;

    /**
     * Constructor for RemoveCommand.
     *
     * @param document the document to remove text from
     * @param start    the start position (inclusive)
     * @param end      the end position (exclusive)
     */
    public RemoveCommand(Document document, int start, int end) {
        this.document = document;
        this.start = start;
        this.end = end;
    }

    @Override
    public void execute() {
        if (!canExecute()) {
            throw new IllegalStateException();
        }

        previousValue = document.getContent().substring(start, end);
        document.remove(start, end);

        executed = true;
    }

    @Override
    public void undo() {
        if (!canExecute() || !executed) {
            throw new IllegalStateException();
        }
        document.insert(start, previousValue);
    }

    @Override
    public boolean canExecute() {
        return document.getState().canEdit();
    }
}
