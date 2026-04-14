package ee.taltech.iti0202.searchengine;

import java.util.ArrayList;
import java.util.List;

public class SearchEngineImpl implements ISearchEngine {

    @Override
    public List<String> search(List<String> items, String query) {
        if (query.length() <= 2) {
            return List.of();
        }

        String queryNormalised = query.toLowerCase();

        List<String> temp = new ArrayList<>();

        for (String i : items) {
            if (i.toLowerCase().equals(queryNormalised)) {
                temp.add(i);
                continue;
            }

            String[] queryMulti = query.split(" ");

            for (String multi : queryMulti) {
                if (multi.charAt(1) == '!') {
                    System.out.println("lol");
                } else {
                    if (!temp.contains(i) && i.toLowerCase().matches(multi.toLowerCase())) {
                        temp.add(i);
                    }
                }
            }
        }

        return temp;
    }
}
