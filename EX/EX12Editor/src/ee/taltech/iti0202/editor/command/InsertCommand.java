package ee.taltech.iti0202.editor.command;

import ee.taltech.iti0202.editor.Document;

/**
 * Insert command - inserts text at a specific position.
 */
public class InsertCommand implements Command {
    Document document;
    int position;
    String text;
    String lastText;
    int lastPosition;
    boolean executed = false;

    /**
     * Constructor for InsertCommand.
     *
     * @param document the document to insert text into
     * @param position the position to insert at
     * @param text     the text to insert
     */
    public InsertCommand(Document document, int position, String text) {
        this.document = document;
        this.position = position;
        this.text = text;
    }

    @Override
    public void execute() {
        if (!canExecute()) {
            throw new IllegalStateException();
        }

        this.lastText = document.getContent();
        this.lastPosition = text.length();

        document.insert(position, text);

        executed = true;
    }

    @Override
    public void undo() {
        if (!canExecute() || !executed) {
            throw new IllegalStateException();
        }

        document.remove(position, lastPosition + position);
    }

    @Override
    public boolean canExecute() {
        return document.getState().canEdit();
    }
}
