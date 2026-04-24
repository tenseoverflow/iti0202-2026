package ee.taltech.iti0202.editor.state;

import ee.taltech.iti0202.editor.Document;

/**
 * Abstract State class for the State pattern.
 * Defines the interface for different document states.
 */
public abstract class State {
    protected Document document;

    /**
     * Constructor for State.
     *
     * @param document the document this state belongs to
     */
    public State(Document document) {
        this.document = document;
    }

    /**
     * Checks if editing is allowed in this state.
     *
     * @return true if editing is allowed, false otherwise
     */
    public abstract boolean canEdit();

    /**
     * Publishes the document.
     * Default behavior throws an exception.
     */
    public void publish() {
        throw new IllegalStateException("Cannot publish from " + getStateName() + " state");
    }

    /**
     * Sends the document for review.
     * Default behavior throws an exception.
     */
    public void review() {
        throw new IllegalStateException("Cannot review from " + getStateName() + " state");
    }

    /**
     * Archives the document.
     * Default behavior throws an exception.
     */
    public void archive() {
        throw new IllegalStateException("Cannot archive from " + getStateName() + " state");
    }

    /**
     * Reverts the document to draft state.
     * Default behavior throws an exception.
     */
    public void revertToDraft() {
        throw new IllegalStateException("Cannot revert to draft from " + getStateName() + " state");
    }

    /**
     * Gets the name of this state.
     *
     * @return the state name
     */
    public abstract String getStateName();
}
