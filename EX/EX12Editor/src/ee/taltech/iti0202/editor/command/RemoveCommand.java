package ee.taltech.iti0202.editor.command;

import ee.taltech.iti0202.editor.Document;

/**
 * Remove command - removes text from a specific range.
 */
public class RemoveCommand implements Command {

    /**
     * Constructor for RemoveCommand.
     *
     * @param document the document to remove text from
     * @param start the start position (inclusive)
     * @param end the end position (exclusive)
     */
    public RemoveCommand(Document document, int start, int end) {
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
