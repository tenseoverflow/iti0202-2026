package ee.taltech.iti0202.socialnetwork.group;

import ee.taltech.iti0202.socialnetwork.message.Message;
import ee.taltech.iti0202.socialnetwork.user.User;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class Group {

    String name;
    User owner;
    List<User> userList = new ArrayList<>();
    List<Message> messageList = new ArrayList<>();

    public Group(String name, User owner) {
        this.name = name;
        this.owner = owner;
        this.userList.add(owner);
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
        if (!userList.contains(user)) {
            userList.add(user);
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

    }

    public void banUser(User user) {

    }

    public Set<User> getBannedUsers() {
        return null;
    }

}
