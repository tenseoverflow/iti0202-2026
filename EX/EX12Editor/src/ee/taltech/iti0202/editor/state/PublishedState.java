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
        return false;
    }

    @Override
    public String getStateName() {
        return "Published";
    }

    @Override
    public void archive() {
        document.setState(new ArchivedState(document));
    }
}
