package ee.taltech.iti0202.searchengine;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SearchEngineTest {

    // DO NOT REMOVE these two variables (especially solution)
    // solution field is used by our autotester to test your tests with different kinds of solutions later
    public static ISearchEngine solution = new SearchEngineImpl();
    private ISearchEngine searchEngine;

    @BeforeEach
    public void setup() {
        this.searchEngine = solution;
    }

    @Test   // Missing import, fix
    public void testExactMatch() {
        // Arrange
        List<String> items = List.of("Tallinn", "Riga", "Vilnius");
        String query = "Tallinn";

        // Act
        List<String> result = searchEngine.search(items, query);

        // Assert
        assertEquals(List.of("Tallinn"), result);   // Also missing an import, fix
    }

    @Test
    public void testCaseInsensitiveMatching() {
        // Arr
        List<String> items = List.of("Tallinn", "Riga", "Vilnius");
        String query = "taLLinn";

        // Act
        List<String> result = searchEngine.search(items, query);

        // Assert
        assertEquals(List.of("Tallinn"), result);   // Also missing an import, fix
    }

    @Test
    public void testPartialMatching() {
        // Arr
        List<String> items = List.of("Tallinn", "Riga", "Vilnius", "Pärnu linn");
        String query = "linn";

        // Act
        List<String> result = searchEngine.search(items, query);

        // Assert
        assertEquals(List.of("Pärnu linn", "Tallinn"), result);   // Also missing an import, fix
    }

    @Test
    public void testMultiKeywordMatching() {
        // Arr
        List<String> items = List.of("Tallinn", "Riga", "Vilnius", "Pärnu linn", "Pärnu rand");
        String query = "Pärnu linn";

        // Act
        List<String> result = searchEngine.search(items, query);

        // Assert
        assertEquals(List.of("Pärnu linn", "Pärnu rand", "Tallinn"), result);   // Also missing an import, fix
    }

    @Test
    public void testExclusionMatching() {
        // Arr
        List<String> items = List.of("Tallinn", "Riga", "Vilnius", "Pärnu linn", "Pärnu rand");
        String query = "Pärnu !linn";

        // Act
        List<String> result = searchEngine.search(items, query);

        // Assert
        assertEquals(List.of("Pärnu rand"), result);   // Also missing an import, fix
    }

    @Test
    public void testEmpty() {
        // Arr
        List<String> items = List.of("Tallinn", "Riga", "Vilnius", "Pärnu linn", "Pärnu rand");
        String query = "";

        // Act
        List<String> result = searchEngine.search(items, query);

        // Assert
        assertEquals(List.of(), result);   // Also missing an import, fix
    }

    @Test
    public void testNone() {
        // Arr
        List<String> items = List.of("Tallinn", "Riga", "Vilnius", "Pärnu linn", "Pärnu rand");
        String query = null;

        // Act
        List<String> result = searchEngine.search(items, query);

        // Assert
        assertEquals(List.of(), result);   // Also missing an import, fix
    }

    @Test
    public void testBlank() {
        // Arr
        List<String> items = List.of("Tallinn", "Riga", "Vilnius", "Pärnu linn", "Pärnu rand");
        String query = "   ";

        // Act
        List<String> result = searchEngine.search(items, query);

        // Assert
        assertEquals(List.of(), result);
    }

    @Test
    public void testMinimum() {
        // Arr
        List<String> items = List.of("Tallinn", "Riga", "Vilnius", "Pärnu linn", "Pärnu rand");
        String query = "a Tallinn";

        // Act
        List<String> result = searchEngine.search(items, query);

        // Assert
        assertEquals(List.of("Tallinn"), result);   // Also missing an import, fix
    }

    @Test
    public void testEmptiness() {
        // Arr
        List<String> items = List.of("Tallinn", "Riga", "Vilnius", "Pärnu linn", "Pärnu rand");
        String query = "  Tallinn";

        // Act
        List<String> result = searchEngine.search(items, query);

        // Assert
        assertEquals(List.of("Tallinn"), result);   // Also missing an import, fix
    }
}
