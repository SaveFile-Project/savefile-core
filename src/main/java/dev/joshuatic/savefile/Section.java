package dev.joshuatic.savefile;

import java.util.*;

/**
 * Represents a section within a SAVEFILE.
 *
 * <p>A section contains key-value pairs and optional comments.</p>
 */
public class Section {

    /**
     * List of comments associated with this section.
     */
    public List<String> comments = new ArrayList<>();

    /**
     * Key-value pairs stored in this section.
     */
    public Map<String, String> values = new LinkedHashMap<>();
}