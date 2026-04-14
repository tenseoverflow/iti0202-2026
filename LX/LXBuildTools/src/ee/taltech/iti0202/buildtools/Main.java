package ee.taltech.iti0202.buildtools;

/**
 * Entry point for the build tools exercise.
 * Run this class to verify that your JsonParser implementation works end-to-end.
 */
public class Main {

    public static void main(String[] args) {
        JsonParser parser = new JsonParser();

        // --- parseUser ---
        String json = "{\"name\":\"Alice\",\"age\":30,\"email\":\"alice@example.com\"}";
        User user = parser.parseUser(json);
        System.out.println("Parsed user:    " + user);
        // Expected: User{name='Alice', age=30, email='alice@example.com'}

        // --- userToJson ---
        User bob = new User("Bob", 25, "bob@example.com");
        String bobJson = parser.userToJson(bob);
        System.out.println("Serialized Bob: " + bobJson);
        // Expected: {"name":"Bob","age":25,"email":"bob@example.com"}

        // --- getField ---
        String field = parser.getField(json, "email");
        System.out.println("Email field:    " + field);
        // Expected: alice@example.com
    }
}
