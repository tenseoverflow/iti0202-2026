package ee.taltech.iti0202.buildtools;

/**
 * A simple model class representing a user.
 * Gson uses this class for JSON serialization and deserialization.
 * Note: fields must match the JSON key names exactly (or use @SerializedName).
 */
public class User {
    private String name;
    private int age;
    private String email;

    /** Required by Gson for deserialization. */
    public User() {
    }

    public User(String name, int age, String email) {
        this.name = name;
        this.age = age;
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public String toString() {
        return "User{name='" + name + "', age=" + age + ", email='" + email + "'}";
    }
}
