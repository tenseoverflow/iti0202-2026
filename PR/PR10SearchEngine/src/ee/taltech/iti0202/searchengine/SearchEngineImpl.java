package ee.taltech.iti0202.searchengine;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Stream;

public class SearchEngineImpl implements ISearchEngine {

    @Override
    public List<String> search(List<String> items, String query) {
        if (query.isEmpty()) {
            return List.of();
        }

        if (query.length() <= 2) {
            return List.of();
        }

        List<String> partialMatches = new ArrayList<>();
        List<String> fullMatches = new ArrayList<>();

        String[] queryMulti = query.toLowerCase().split(" ");

        List<String> donts = new ArrayList<>();
        List<String> dos = new ArrayList<>();

        for (String multi : queryMulti) {
            if (multi.charAt(0) == '!') {
                donts.add(multi.substring(1));
            } else {
                dos.add(multi);
            }
        }

        for (String i : items) {
            for (String doers : dos) {
                Pattern fullWord = Pattern.compile("(?<!\\p{L})" + Pattern.quote(doers) + "(?!\\p{L})",
                        Pattern.CASE_INSENSITIVE | Pattern.UNICODE_CASE);

                if (fullWord.matcher(i).find()) {
                    fullMatches.add(i);
                    break;
                } else if (i.toLowerCase().matches(".*" + doers + ".*")) {
                    partialMatches.add(i);
                    break;
                }
            }


            for (String donters : donts) {
                if (i.toLowerCase().matches(".*" + donters + ".*")) {
                    fullMatches.remove(i);
                    partialMatches.remove(i);
                    break;
                }
            }
        }

        System.out.println("dos = " + dos);
        System.out.println("fullMatches = " + fullMatches);
        System.out.println("partialMatches = " + partialMatches);

        return Stream.concat(fullMatches.stream(), partialMatches.stream()).toList();
    }
}
