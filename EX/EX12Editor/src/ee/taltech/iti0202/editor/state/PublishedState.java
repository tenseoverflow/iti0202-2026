package ee.taltech.iti0202.editor.state;

import ee.taltech.iti0202.editor.Document;

/**
 * Published state - document is published, editing not allowed.
 * Can transition to Archived state.
 */
public class PublishedState extends State {

    /**
     * Constructor for PublishedState.
     *
     * @param document the document this state belongs to
     */
    public PublishedState(Document document) {
        super(document);
    }

    @Override
    public boolean canEdit() {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @Override
    public String getStateName() {
        throw new UnsupportedOperationException("Not implemented yet");
    }
}
