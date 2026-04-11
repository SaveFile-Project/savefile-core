package dev.joshuatic.savefile;

import java.io.*;

/**
 * Parses SAVEFILE data from files or character streams.
 *
 * <p>This parser supports:</p>
 * <ul>
 *     <li>Section-based structure ([section])</li>
 *     <li>Key-value pairs (key=value)</li>
 *     <li>Comments (# and //)</li>
 * </ul>
 *
 * <p>Empty lines and comments are ignored during parsing.</p>
 */
public class SaveParser {

    /**
     * Parses a SAVEFILE from a file.
     *
     * @param file the file to read
     * @return the parsed SaveFile
     * @throws Exception if parsing fails
     */
    public static SaveFile parse(File file) throws Exception {
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            return parse(reader);
        }
    }

    /**
     * Parses a SAVEFILE from a BufferedReader.
     *
     * @param reader the input reader
     * @return the parsed SaveFile
     * @throws Exception if parsing fails
     */
    public static SaveFile parse(BufferedReader reader) throws Exception {
        SaveFile save = new SaveFile();

        String firstLine = reader.readLine();
        validateHeader(firstLine);

        String line;
        String currentSection = null;

        while ((line = reader.readLine()) != null) {

            line = stripComments(line);
            line = line.trim();

            if (line.isEmpty()) continue;

            if (isSection(line)) {
                currentSection = getSectionName(line);
                continue;
            }

            if (line.contains("=")) {
                if (currentSection == null) {
                    throw new SaveException("Key-value outside section: " + line);
                }

                String[] kv = line.split("=", 2);
                save.set(currentSection, kv[0].trim(), kv[1].trim());
            }
        }

        return save;
    }

    // ==============================
    // Helper Methods
    // ==============================

    /**
     * Validates the SAVEFILE header and version.
     *
     * @param firstLine the first line of the file
     * @throws SaveException if the header or version is invalid
     */
    private static void validateHeader(String firstLine) throws SaveException {
        if (firstLine == null || !firstLine.startsWith("SAVEFILE")) {
            throw new SaveException("Invalid SAVEFILE header");
        }

        String[] parts = firstLine.split(" ");
        if (parts.length < 2) {
            throw new SaveException("Missing version");
        }

        String version = parts[1];
        if (!version.equals("v1")) {
            throw new SaveException("Unsupported version: " + version);
        }
    }

    /**
     * Checks if a line defines a section.
     *
     * @param line the line to check
     * @return true if the line is a section
     */
    private static boolean isSection(String line) {
        return line.startsWith("[") && line.endsWith("]");
    }

    /**
     * Extracts the section name from a section line.
     *
     * @param line the section line
     * @return the section name
     */
    private static String getSectionName(String line) {
        return line.substring(1, line.length() - 1);
    }

    /**
     * Removes comments from a line.
     *
     * <p>Supports both '#' and '//' comment styles.</p>
     *
     * @param line the input line
     * @return the line with comments removed
     */
    private static String stripComments(String line) {
        int hashIndex = line.indexOf('#');
        int slashIndex = line.indexOf("//");

        int commentIndex = -1;

        if (hashIndex >= 0 && slashIndex >= 0) {
            commentIndex = Math.min(hashIndex, slashIndex);
        } else if (hashIndex >= 0) {
            commentIndex = hashIndex;
        } else if (slashIndex >= 0) {
            commentIndex = slashIndex;
        }

        if (commentIndex >= 0) {
            return line.substring(0, commentIndex);
        }

        return line;
    }
}