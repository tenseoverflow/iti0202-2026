package ee.taltech.iti0202.buildtools;

import com.google.gson.Gson;

/**
 * A simple JSON parser utility using the Gson library.
 *
 * NOTE: This file will NOT compile without Gson on the classpath.
 * That is intentional — Part 1 of the exercise asks you to experience this failure.
 * Parts 2 and 3 will fix this using Maven and Gradle respectively.
 */
public class JsonParser {

    private final Gson gson;

    public JsonParser() {
        this.gson = new Gson();
    }

    /**
     * Deserialize a JSON string into a User object.
     *
     * Example input:  {"name":"Alice","age":30,"email":"alice@example.com"}
     * Expected output: User{name='Alice', age=30, email='alice@example.com'}
     *
     * @param json a valid JSON string representing a User
     * @return the corresponding User object
     */
    public User parseUser(String json) {
        // TODO: use gson to deserialize the json string into a User object
        return null;
    }

    /**
     * Serialize a User object into a JSON string.
     *
     * Example input:  new User("Alice", 30, "alice@example.com")
     * Expected output: {"name":"Alice","age":30,"email":"alice@example.com"}
     *
     * @param user the User object to serialize
     * @return a JSON string representation of the user
     */
    public String userToJson(User user) {
        // TODO: use gson to serialize the user object into a JSON string
        return null;
    }

    /**
     * Parse a JSON string and return the value of a single named field as a String.
     *
     * Example input:  json   = {"name":"Alice","age":30,"email":"alice@example.com"}
     *                 field  = "name"
     * Expected output: "Alice"
     *
     * Hint: Gson can parse into a generic JsonObject — look up com.google.gson.JsonObject
     *
     * @param json      a valid JSON string
     * @param fieldName the name of the field to extract
     * @return the string value of the field, or null if the field does not exist
     */
    public String getField(String json, String fieldName) {
        // TODO: parse the json string as a JsonObject and return the value of fieldName
        return null;
    }
}
