package ee.taltech.iti0202.abstraction.storage;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * SFTP-like storage that groups uploaded files into numbered directories.
 */
public class SftpStorage implements Storage {

    private final Map<String, Map<String, String>> directories = new HashMap<>();

    private Integer counter = 1;

    /**
     * Upload the payload as a new file into the current directory.
     * Files are named "file-{number}.dat" with incrementing numbers.
     * Number starts from 1.
     * Each directory holds a maximum of 10 files.
     * Example:
     * "uploads1" -> "file-1.dat" -> data1
     * "uploads1" -> "file-2.dat" -> data2
     *
     * @param data payload to store in directory
     */
    @Override
    public void upload(final String data) {
        if (directories.isEmpty() || directories.get("uploads" + directories.size()).size() % 10 == 0) {
            directories.put("uploads" + (directories.size() + 1), new HashMap<>());
        }

        Map<String, String> getTheKey = directories.get("uploads" + directories.size());

        getTheKey.put("file-" + (counter++) + ".dat", data);
    }

    /**
     * Return an unmodifiable view of the directory structure.
     * Used only for testing - DO NOT MODIFY!
     * The map keys are directory names (e.g. "uploads1") and values are maps with
     * file name -> payload pairs.
     *
     * @return unmodifiable map of directories to (fileName -> payload) maps
     */
    public Map<String, Map<String, String>> getDirectoryStructure() {
        return Collections.unmodifiableMap(directories);
    }
}

