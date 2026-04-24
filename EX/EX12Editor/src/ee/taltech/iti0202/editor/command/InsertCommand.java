package ee.taltech.iti0202.editor.command;

import ee.taltech.iti0202.editor.Document;

/**
 * Insert command - inserts text at a specific position.
 */
public class InsertCommand implements Command {

    /**
     * Constructor for InsertCommand.
     *
     * @param document the document to insert text into
     * @param position the position to insert at
     * @param text the text to insert
     */
    public InsertCommand(Document document, int position, String text) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @Override
    public void execute() {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @Override
    public void undo() {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @Override
    public boolean canExecute() {
        throw new UnsupportedOperationException("Not implemented yet");
    }
}
