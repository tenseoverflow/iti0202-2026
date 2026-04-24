package ee.taltech.iti0202.editor.state;

import ee.taltech.iti0202.editor.Document;

/**
 * Draft state - initial state where editing is allowed.
 * Can transition to Review state.
 */
public class DraftState extends State {

    /**
     * Constructor for DraftState.
     *
     * @param document the document this state belongs to
     */
    public DraftState(Document document) {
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
