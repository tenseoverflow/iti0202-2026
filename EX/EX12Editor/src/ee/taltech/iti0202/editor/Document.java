package ee.taltech.iti0202.editor;

import ee.taltech.iti0202.editor.state.State;
import ee.taltech.iti0202.editor.state.DraftState;

/**
 * Document class that maintains text content and manages state transitions.
 * The document's state determines what operations are allowed.
 */
public class Document {
    private StringBuilder content;
    private State state;

    /**
     * Creates a new document in Draft state.
     */
    public Document() {
        this.content = new StringBuilder();
        this.state = new DraftState(this);
    }

    /**
     * Gets the current content of the document.
     *
     * @return the document content as a string
     */
    public String getContent() {
        return content.toString();
    }

    /**
     * Gets the current state of the document.
     *
     * @return the current state
     */
    public State getState() {
        return state;
    }

    /**
     * Sets the state of the document.
     *
     * @param state the new state
     */
    public void setState(State state) {
        this.state = state;
    }

    /**
     * Inserts text at the specified position.
     *
     * @param position the position to insert at
     * @param text the text to insert
     */
    public void insert(int position, String text) {
        if (position < 0 || position > content.length()) {
            throw new IndexOutOfBoundsException("Invalid position: " + position);
        }
        content.insert(position, text);
    }

    /**
     * Removes text from start position to end position.
     *
     * @param start the start position (inclusive)
     * @param end the end position (exclusive)
     */
    public void remove(int start, int end) {
        if (start < 0 || end > content.length() || start > end) {
            throw new IndexOutOfBoundsException("Invalid range: " + start + " to " + end);
        }
        content.delete(start, end);
    }

    /**
     * Replaces text from start to end position with new text.
     *
     * @param start the start position (inclusive)
     * @param end the end position (exclusive)
     * @param text the new text
     */
    public void replace(int start, int end, String text) {
        if (start < 0 || end > content.length() || start > end) {
            throw new IndexOutOfBoundsException("Invalid range: " + start + " to " + end);
        }
        content.replace(start, end, text);
    }

    /**
     * Publishes the document (state transition).
     */
    public void publish() {
        state.publish();
    }

    /**
     * Sends the document for review (state transition).
     */
    public void review() {
        state.review();
    }

    /**
     * Archives the document (state transition).
     */
    public void archive() {
        state.archive();
    }

    /**
     * Reverts the document to draft state (state transition).
     */
    public void revertToDraft() {
        state.revertToDraft();
    }
}
