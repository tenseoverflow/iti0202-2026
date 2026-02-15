package ee.taltech.iti0202.webbrowser;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class WebBrowser {

    private String homePage = "google.com";

    String currentPage = homePage;

    private final Set<String> bookmarks = new LinkedHashSet<>();
    private final Map<String, Integer> visitsPerUrl = new LinkedHashMap<>();
    private final List<String> history = new ArrayList<>();
    private final Deque<String> pathBack = new ArrayDeque<>(); // Stack
    private final Deque<String> pathForward = new ArrayDeque<>(); // Pinu

    /**
     * Constructor.
     * Register the initial homePage ("google.com") in your datastructures.
     */
    public WebBrowser() {
        currentPage = homePage;

        updateStats(homePage);
    }

    static void main(String[] args) {
        final WebBrowser webBrowser = new WebBrowser();
        System.out.println(webBrowser.getCurrentUrl());  // google.com
        webBrowser.setHomePage("neti.ee");
        webBrowser.goTo("facebook.com");
        webBrowser.back();
        webBrowser.back();
        System.out.println(webBrowser.getHistory());  // [google.com, facebook.com, google.com]
        System.out.println(webBrowser.getTop3VisitedPages());

        final WebBrowser otherBrowser = new WebBrowser();
        System.out.println(otherBrowser.getCurrentUrl());  // google.com
        otherBrowser.setHomePage("neti.ee");
        otherBrowser.goTo("facebook.com");
        otherBrowser.back();
        System.out.println(otherBrowser.getCurrentUrl());  // google.com
        otherBrowser.forward();
        System.out.println(otherBrowser.getCurrentUrl());  // facebook.com

        System.out.println(otherBrowser.getHistory()); // [google.com, facebook.com, google.com, facebook.com]

        System.out.println(otherBrowser.getTop3VisitedPages());
    }

    /**
     * Returns the current url (string).
     *
     * @return the current url
     */
    public String getCurrentUrl() {
        return currentPage;
    }

    /**
     * Go to a webpage.
     *
     * @param url where to go
     */
    public void goTo(String url) {
        if (currentPage.equals(url)) {
            return;
        }

        pathBack.push(currentPage);

        currentPage = url;

        pathForward.clear();

        updateStats(currentPage);
    }

    /**
     * Goes back to previous page.
     */
    public void back() {
        if (pathBack.isEmpty()) {
            return;
        }

        pathForward.push(currentPage);

        currentPage = pathBack.pop();

        updateStats(currentPage);
    }

    /**
     * Goes forward to next page.
     */
    public void forward() {
        if (pathForward.isEmpty()) {
            return;
        }

        System.out.println("pathForward = " + pathForward);

        pathBack.push(currentPage);

        currentPage = pathForward.pop();

        updateStats(currentPage);
    }

    /**
     * Goes to the homepage.
     */
    public void homePage() {
        goTo(homePage);
    }

    /**
     * Sets the homePage.
     *
     * @param homePage a new value for homePage variable.
     */
    public void setHomePage(String homePage) {
        this.homePage = homePage;
    }

    /**
     * Returns a list of all visited pages.
     * <p>
     * Not to be confused with pages in your back-history.
     * <p>
     * For example, if you visit "facebook.com" and hit back(),
     * then the whole history would be: ["google.com", "facebook.com", "google.com"]
     *
     * @return list of all visited pages
     */
    public List<String> getHistory() {
        return history;
    }

    /**
     * Get top 3 visited pages.
     * If several pages are visited the same number of times,
     * first put the one that's been visited earlier for the first time
     * i.e. Homepage -> Facebook -> Twitter -> Facebook -> Homepage
     * output:
     * google.com - 2 visits
     * facebook.com - 2 visits
     * twitter.com - 1 visit
     * <p>
     * hint: to fulfill the aforementioned requirement, you need a specific data structure for the page visit counter
     * Which one holds key-value pairs and preserves the order in which they were added?
     *
     * @return a String that contains top three visited pages separated with a newline "\n"
     */
    public String getTop3VisitedPages() {
        //        Map<String, Integer> visitsPerUrlTemp = new LinkedHashMap<>(visitsPerUrl);
        //
        //        List<Integer> maxValue = new ArrayList<>();
        //
        //        int maximumLen = Math.min(3, visitsPerUrlTemp.size());
        //        for (int i = 0; i < maximumLen; i++) {
        //            Integer max = Collections.max(visitsPerUrlTemp.values());
        //            maxValue.add(max);
        //            visitsPerUrlTemp.values().remove(max);
        //        }
        //
        //        StringBuilder visits = new StringBuilder();
        //        for (Map.Entry<String, Integer> entry : visitsPerUrl.entrySet()) {
        //            for (Integer integer : maxValue) {
        //                if (entry.getValue().equals(integer)) {
        //                    visits.append("\n").append(entry.getKey()).append(" - ").append(entry.getValue())
        //                            .append(entry.getValue().equals(1) ? " visit" : " visits");
        //                    break;
        //                }
        //            }
        //        }
        //
        //        return visits.toString();

        List<Map.Entry<String, Integer>> entries = new ArrayList<>(visitsPerUrl.entrySet());

        //        Collections.sort(entries, new Comparator<Map.Entry<String, Integer>>() {
        //            @Override
        //            public int compare(Map.Entry<String, Integer> o1, Map.Entry<String, Integer> o2) {
        //                return o2.getValue().compareTo(o1.getValue());
        //            }
        //        });

        entries.sort((o1, o2) -> o2.getValue().compareTo(o1.getValue()));

        StringBuilder visits = new StringBuilder();
        for (int i = 0; i < Math.min(3, entries.size()); i++) {
            Map.Entry<String, Integer> entry = entries.get(i);
            visits.append("\n").append(entry.getKey()).append(" - ").append(entry.getValue())
                    .append(entry.getValue().equals(1) ? " visit" : " visits");
        }

        return visits.toString();
    }

    /**
     * Helper.
     *
     * @param url Url.
     */
    private void updateStats(String url) {
        history.add(url);

        if (visitsPerUrl.containsKey(url)) {
            visitsPerUrl.put(url, visitsPerUrl.get(url) + 1);
        } else {
            visitsPerUrl.put(url, 1);
        }
    }

    /**
     * Add the current webpage as a bookmark.
     */
    public void addAsBookmark() {
        bookmarks.add(currentPage);
    }

    /**
     * Remove a bookmark.
     *
     * @param bookmark to remove
     */
    public void removeBookmark(String bookmark) {
        bookmarks.remove(bookmark);
    }

    public List<String> getBookmarks() {
        return new ArrayList<>(bookmarks);
    }
}
