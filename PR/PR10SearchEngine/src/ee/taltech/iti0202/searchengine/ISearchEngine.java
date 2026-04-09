package ee.taltech.iti0202.searchengine;

import java.util.List;

public interface ISearchEngine {
    /**
     * Performs a search on presented items with a defined query
     * @param items list of items
     * @param query search query
     * @return items that matched the query
     */
    List<String> search(List<String> items, String query);

}
