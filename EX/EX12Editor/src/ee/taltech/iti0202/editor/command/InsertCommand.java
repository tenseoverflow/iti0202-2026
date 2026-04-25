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
            return;
        }

        this.lastText = document.getContent();
        this.lastPosition = text.length();

        document.insert(position, text);
    }

    @Override
    public void undo() {
        if (!canExecute() || (lastText.isEmpty())) {
            return;
        }

        document.remove(position, lastPosition + position);
    }

    @Override
    public boolean canExecute() {
        return document.getState().canEdit();
    }
}
