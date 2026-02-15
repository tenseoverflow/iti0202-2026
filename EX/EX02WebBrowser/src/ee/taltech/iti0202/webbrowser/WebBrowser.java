package ee.taltech.iti0202.webbrowser;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Stack;

public class WebBrowser {

    private final String homePage = "google.com";

    String currentPage = homePage;

    private final List<String> bookmarks = new ArrayList<>();
    private final Map<String, Integer> visitsPerUrl = new LinkedHashMap<>();
    private final Stack<String> history = new Stack<>();
    private final Deque<String> pathBack = new ArrayDeque<>();
    private final Deque<String> pathForward = new ArrayDeque<>();

    /**
     * Constructor.
     * Register the initial homePage ("google.com") in your datastructures.
     */
    public WebBrowser() {
        String webHomePage = homePage;

        updateStats(webHomePage);
    }

    static void main(String[] args) {
        final WebBrowser webBrowser = new WebBrowser();
        System.out.println(webBrowser.getCurrentUrl());  // google.com
        webBrowser.setHomePage("neti.ee");
        webBrowser.goTo("facebook.com");
        webBrowser.back();
        webBrowser.back();
        System.out.println(webBrowser.getHistory());  // [google.com, facebook.com, google.com]

        final WebBrowser otherBrowser = new WebBrowser();
        System.out.println(otherBrowser.getCurrentUrl());  // google.com
        otherBrowser.setHomePage("neti.ee");
        otherBrowser.goTo("facebook.com");
        otherBrowser.back();
        System.out.println(otherBrowser.getCurrentUrl());  // google.com
        otherBrowser.forward();
        System.out.println(otherBrowser.getCurrentUrl());  // facebook.com

        System.out.println(otherBrowser.getHistory()); // [google.com, facebook.com, google.com, facebook.com]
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
        history.push(currentPage);

        currentPage = url;
    }

    /**
     * Goes back to previous page.
     */
    public void back() {


        currentPage = pathBack.pop();

    }

    /**
     * Goes forward to next page.
     */
    public void forward() {
        //TODO: implement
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
        //TODO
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
        //TODO: implement
        return null;
    }

    /**
     * Helper.
     *
     * @param url
     */
    private void updateStats(String url) {
        history.push(url);
        pathBack.push(url);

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
        return bookmarks;
    }
}
