import ee.taltech.iti0202.buildtools.JsonParser;
import ee.taltech.iti0202.buildtools.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class JsonParserTest {

    private JsonParser parser;

    @BeforeEach
    void setUp() {
        parser = new JsonParser();
    }

    @Test
    void testParseUserName() {
        String json = "{\"name\":\"Alice\",\"age\":30,\"email\":\"alice@example.com\"}";
        User user = parser.parseUser(json);
        assertNotNull(user, "parseUser should not return null");
        assertEquals("Alice", user.getName());
    }

    @Test
    void testParseUserAge() {
        String json = "{\"name\":\"Alice\",\"age\":30,\"email\":\"alice@example.com\"}";
        User user = parser.parseUser(json);
        assertNotNull(user);
        assertEquals(30, user.getAge());
    }

    @Test
    void testParseUserEmail() {
        String json = "{\"name\":\"Alice\",\"age\":30,\"email\":\"alice@example.com\"}";
        User user = parser.parseUser(json);
        assertNotNull(user);
        assertEquals("alice@example.com", user.getEmail());
    }

    @Test
    void testParseUserDifferentValues() {
        String json = "{\"name\":\"Bob\",\"age\":22,\"email\":\"bob@test.org\"}";
        User user = parser.parseUser(json);
        assertNotNull(user);
        assertEquals("Bob", user.getName());
        assertEquals(22, user.getAge());
        assertEquals("bob@test.org", user.getEmail());
    }

    @Test
    void testUserToJsonContainsName() {
        User user = new User("Alice", 30, "alice@example.com");
        String json = parser.userToJson(user);
        assertNotNull(json, "userToJson should not return null");
        assertTrue(json.contains("Alice"), "JSON should contain the user's name");
    }

    @Test
    void testUserToJsonContainsAge() {
        User user = new User("Alice", 30, "alice@example.com");
        String json = parser.userToJson(user);
        assertNotNull(json);
        assertTrue(json.contains("30"), "JSON should contain the user's age");
    }

    @Test
    void testUserToJsonContainsEmail() {
        User user = new User("Alice", 30, "alice@example.com");
        String json = parser.userToJson(user);
        assertNotNull(json);
        assertTrue(json.contains("alice@example.com"), "JSON should contain the user's email");
    }

    @Test
    void testUserToJsonRoundTrip() {
        User original = new User("Charlie", 40, "charlie@example.com");
        String json = parser.userToJson(original);
        User parsed = parser.parseUser(json);
        assertNotNull(parsed);
        assertEquals(original.getName(), parsed.getName());
        assertEquals(original.getAge(), parsed.getAge());
        assertEquals(original.getEmail(), parsed.getEmail());
    }

    @Test
    void testGetFieldName() {
        String json = "{\"name\":\"Alice\",\"age\":30,\"email\":\"alice@example.com\"}";
        assertEquals("Alice", parser.getField(json, "name"));
    }

    @Test
    void testGetFieldEmail() {
        String json = "{\"name\":\"Alice\",\"age\":30,\"email\":\"alice@example.com\"}";
        assertEquals("alice@example.com", parser.getField(json, "email"));
    }

    @Test
    void testGetFieldMissing() {
        String json = "{\"name\":\"Alice\",\"age\":30}";
        assertNull(parser.getField(json, "email"),
                "getField should return null for a field that does not exist");
    }

    @Test
    void testGetFieldAge() {
        String json = "{\"name\":\"Alice\",\"age\":30,\"email\":\"alice@example.com\"}";
        assertEquals("30", parser.getField(json, "age"));
    }
}
