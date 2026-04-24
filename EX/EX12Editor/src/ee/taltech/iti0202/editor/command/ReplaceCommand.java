package ee.taltech.iti0202.editor.command;

import ee.taltech.iti0202.editor.Document;

/**
 * Replace command - replaces text in a specific range with new text.
 */
public class ReplaceCommand implements Command {

    /**
     * Constructor for ReplaceCommand.
     *
     * @param document the document to replace text in
     * @param start the start position (inclusive)
     * @param end the end position (exclusive)
     * @param newText the new text to insert
     */
    public ReplaceCommand(Document document, int start, int end, String newText) {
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
