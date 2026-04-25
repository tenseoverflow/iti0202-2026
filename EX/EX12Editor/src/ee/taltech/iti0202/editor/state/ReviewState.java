package ee.taltech.iti0202.editor.state;

import ee.taltech.iti0202.editor.Document;

/**
 * Review state - document is under review, editing not allowed.
 * Can transition to Published or back to Draft.
 */
public class ReviewState extends State {

    /**
     * Constructor for ReviewState.
     *
     * @param document the document this state belongs to
     */
    public ReviewState(Document document) {
        super(document);
    }

    @Override
    public boolean canEdit() {
        return false;
    }

    @Override
    public String getStateName() {
        return "Review";
    }

    @Override
    public void publish() {
        document.setState(new PublishedState(document));
    }

    @Override
    public void revertToDraft() {
        document.setState(new DraftState(document));
    }
}
