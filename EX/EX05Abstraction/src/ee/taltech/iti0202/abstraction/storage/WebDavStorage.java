package ee.taltech.iti0202.abstraction.storage;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * WebDAV-like storage that wraps uploaded content into a simple XML document.
 */
public class WebDavStorage implements Storage {

    private static final String FORMAT_STRING = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>"
            + "<document><content>%s</content><timestamp>%s</timestamp></document>";
    private final List<String> storedDocuments = new ArrayList<>();

    /**
     * Store the payload as an XML document with a timestamp.
     * Hint: For time you can use LocalDateTime.now()
     *
     * @param data payload to store inside the XML content element
     */
    @Override
    public void upload(final String data) {
        storedDocuments.add(String.format(FORMAT_STRING, data, LocalDateTime.now()));
    }

    /**
     * Return an unmodifiable list of stored XML documents.
     * Used only for testing - DO NOT MODIFY!
     *
     * @return list containing stored XML documents in insertion order
     */
    public List<String> getDocuments() {
        return Collections.unmodifiableList(storedDocuments);
    }
}

