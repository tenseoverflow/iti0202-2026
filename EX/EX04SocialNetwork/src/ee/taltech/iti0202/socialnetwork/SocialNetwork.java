package ee.taltech.iti0202.socialnetwork;

import ee.taltech.iti0202.socialnetwork.feed.Feed;
import ee.taltech.iti0202.socialnetwork.group.Group;
import ee.taltech.iti0202.socialnetwork.user.User;

import java.util.HashSet;
import java.util.Set;

public class SocialNetwork {

    Set<Group> groupList = new HashSet<>();

    public void registerGroup(Group group) {
        groupList.add(group);
    }

    public Set<Group> getGroups() {
        return groupList;
    }

    public Feed getFeedForUser(User user) {
        return null;
    }

    public void banUser(User user) {

    }
}
