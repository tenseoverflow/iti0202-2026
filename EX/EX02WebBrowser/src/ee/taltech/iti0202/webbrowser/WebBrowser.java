package ee.taltech.iti0202.webbrowser;

import java.util.List;

public class WebBrowser {

    private String homePage = "google.com";

    // replace question marks with the most suitable data structures for each variable
    // i.e. private final List<String> abc = new ArrayList()<>;
    // These attributes are commented out to prevent compilation errors, please uncomment them.

    // private final ???<String> bookmarks = new ???;
    // private final ???<String, Integer> visitsPerUrl = new ???;
    // private final ???<String> history = new ???;
    // private final ???<String> pathBack = new ???;
    // private final ???<String> pathForward = new ???;

    /**
     * Constructor.
     * Register the initial homePage ("google.com") in your datastructures.
     */
    public WebBrowser() {
        //TODO: implement
    }

    public static void main(String[] args) {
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
        //TODO: implement
        return null;
    }

    /**
     * Go to a webpage.
     *
     * @param url where to go
     */
    public void goTo(String url) {
        //TODO: implement
    }

    /**
     * Goes back to previous page.
     */
    public void back() {
        //TODO: implement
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
        //TODO: implement
    }

    /**
     * Sets the homePage.
     *
     * @param homePage a new value for homePage variable.
     */
    public void setHomePage(String homePage) {
        //TODO: implement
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
        //TODO: implement
        return null;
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
     * Add the current webpage as a bookmark.
     */
    public void addAsBookmark() {
        //TODO: implement
    }

    /**
     * Remove a bookmark.
     *
     * @param bookmark to remove
     */
    public void removeBookmark(String bookmark) {
        //TODO: implement
    }

    public List<String> getBookmarks() {
        //TODO: implement
        return null;
    }
}
