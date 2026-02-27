package ee.taltech.iti0202.socialnetwork.user;

import ee.taltech.iti0202.socialnetwork.group.Group;

import java.util.Set;

public class User {
    private final String name;
    private Integer age;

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
        
    }

    public void removeGroup(Group group) {

    }

    public Set<Group> getGroups() {
        return null;
    }
}