package ee.taltech.iti0202.editor.state;

import ee.taltech.iti0202.editor.Document;

/**
 * Archived state - document is archived, editing not allowed.
 * This is a final state with no transitions.
 */
public class ArchivedState extends State {

    /**
     * Constructor for ArchivedState.
     *
     * @param document the document this state belongs to
     */
    public ArchivedState(Document document) {
        super(document);
    }

    @Override
    public boolean canEdit() {
        return false;
    }

    @Override
    public String getStateName() {
        return "Archived";
    }
}
