package ee.taltech.iti0202.socialnetwork.group;

import ee.taltech.iti0202.socialnetwork.message.Message;
import ee.taltech.iti0202.socialnetwork.user.User;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Group {

    private String name;
    private User owner;
    private final List<User> userList = new ArrayList<>();
    private final List<Message> messageList = new ArrayList<>();

    private final Set<User> bannedUsers = new HashSet<>();

    public Group(String name, User owner) {
        this.name = name;
        this.owner = owner;
        this.userList.add(owner);
        owner.addGroup(this);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public User getOwner() {
        return owner;
    }

    public void setOwner(User user) {
        if (userList.contains(user)) {
            owner = user;
        }
    }

    public void addUser(User user) {
        if (!userList.contains(user) && !bannedUsers.contains(user)) {
            userList.add(user);
            user.addGroup(this);
        }
    }

    public List<User> getParticipants() {
        return userList;
    }

    public void publishMessage(Message message) {
        if (userList.contains(message.getAuthor())) {
            messageList.add(message);
        }
    }

    public List<Message> getMessages() {
        return messageList;
    }

    public void removeUser(User user) {
        if (userList.contains(user)) {
            userList.remove(user);

            if (user.equals(owner)) {
                if (userList.isEmpty()) {
                    owner = null;
                } else {
                    owner = userList.getFirst();
                }
            }

            // for (Message message : messageList) {
            //     if (message.getAuthor().equals(user)) {
            //         messageList.remove(message);
            //     }
            // }
            messageList.removeIf(message -> message.getAuthor().equals(user));

            user.removeGroup(this);
        }
    }

    public void banUser(User user) {
        this.removeUser(user);

        bannedUsers.add(user);
    }

    public Set<User> getBannedUsers() {
        return bannedUsers;
    }

}
