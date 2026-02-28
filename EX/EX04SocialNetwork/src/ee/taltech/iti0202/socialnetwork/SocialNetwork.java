package ee.taltech.iti0202.socialnetwork;

import ee.taltech.iti0202.socialnetwork.feed.Feed;
import ee.taltech.iti0202.socialnetwork.group.Group;
import ee.taltech.iti0202.socialnetwork.message.Message;
import ee.taltech.iti0202.socialnetwork.user.User;

import java.util.HashSet;
import java.util.Set;

public class SocialNetwork {

    private final Set<Group> groupList = new HashSet<>();

    public void registerGroup(Group group) {
        groupList.add(group);
    }

    public Set<Group> getGroups() {
        return groupList;
    }

    public Feed getFeedForUser(User user) {
        Set<Message> messagesForUser = new HashSet<>();
        for (Group group : groupList) {
            if (group.getParticipants().contains(user)) {
                messagesForUser.addAll(group.getMessages());
            }
        }

        return new Feed(user, messagesForUser);
    }

    public void banUser(User user) {
        for (Group group : groupList) {
            if (group.getParticipants().contains(user)) {
                group.banUser(user);
            }
        }
    }
}
