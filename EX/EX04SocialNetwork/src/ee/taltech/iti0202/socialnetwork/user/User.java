package ee.taltech.iti0202.socialnetwork.user;

import ee.taltech.iti0202.socialnetwork.group.Group;

import java.util.HashSet;
import java.util.Set;

public class User {
    private final String name;
    private Integer age;
    private final Set<Group> groups = new HashSet<>();

    public User(String name) {
        this.name = name;
    }

    public User(String name, Integer age) {
        this(name);
        this.age = age;
    }

    public String getName() {
        return this.name;
    }

    public Integer getAge() {
        return this.age;
    }

    public void addGroup(Group group) {
        group.addUser(this);
        groups.add(group);
    }

    public void removeGroup(Group group) {
        group.removeUser(this);
        groups.remove(group);
    }

    public Set<Group> getGroups() {
        return groups;
    }
}
