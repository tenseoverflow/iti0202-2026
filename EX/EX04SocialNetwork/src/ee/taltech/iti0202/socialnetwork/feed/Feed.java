package ee.taltech.iti0202.socialnetwork.feed;

import ee.taltech.iti0202.socialnetwork.message.Message;
import ee.taltech.iti0202.socialnetwork.user.User;

import java.util.Set;

public class Feed {
    User user;
    Set<Message> messages;

    public Feed(User user, Set<Message> messages) {
        this.user = user;
        this.messages = messages;
    }

    public Set<Message> getMessages() {
        return messages;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
