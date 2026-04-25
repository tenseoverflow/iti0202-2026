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
        return true;
    }

    @Override
    public String getStateName() {
        return "Draft";
    }

    @Override
    public void review() {
        document.setState(new ReviewState(document));
    }
}
