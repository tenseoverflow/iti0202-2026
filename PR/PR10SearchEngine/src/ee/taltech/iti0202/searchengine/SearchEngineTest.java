package ee.taltech.iti0202.searchengine;

import java.util.List;

public class SearchEngineTest {

    // DO NOT REMOVE these two variables (especially solution)
    // solution field is used by our autotester to test your tests with different kinds of solutions later
    public static ISearchEngine solution = new SearchEngineImpl();
    private ISearchEngine searchEngine;

    // Replace this comment with either @BeforeMethod (for TestNG) or @BeforeEach (JUnit5)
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

}
