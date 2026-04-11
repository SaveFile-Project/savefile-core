package dev.joshuatic.savefile;

import java.io.File;
import java.io.FileInputStream;
import java.util.HashMap;
import java.util.Map;

/**
 * Represents a SAVEFILE in memory.
 *
 * <p>A SaveFile consists of multiple sections, where each section contains
 * key-value pairs. Sections are created dynamically when values are set.</p>
 *
 * <p>This class serves as the main API for interacting with SAVEFILE data,
 * allowing reading, writing, and modification of structured data.</p>
 *
 * <p>Example SAVEFILE format:</p>
 * <pre>
 * SAVEFILE v1
 *
 * [player]
 * name=TestUser
 * health=20
 * </pre>
 */
public class SaveFile {
    private final Map<String, Section> sections = new HashMap<>();

    /**
     * Sets a value inside a section.
     *
     * <p>If the section does not exist, it will be created automatically.</p>
     *
     * @param section the section name
     * @param key     the key within the section
     * @param value   the value to store
     */
    public void set(String section, String key, String value) {
        sections.computeIfAbsent(section, s -> new Section()).values.put(key, value);
    }

    /**
     * Retrieves a value from a section.
     *
     * @param section the section name
     * @param key     the key within the section
     * @return the value, or {@code null} if not found
     */
    public String get(String section, String key) {
        Section sec = sections.get(section);
        return sec != null ? sec.values.get(key) : null;
    }

    /**
     * Returns all sections in this SaveFile.
     *
     * @return a map of section names to Section objects
     */
    public Map<String, Section> getSections() {
        return sections;
    }

    /**
     * Writes this SaveFile to a file in plain text (.save) format.
     *
     * @param file the file to write to
     * @throws Exception if writing fails
     */
    public void save(File file) throws Exception {
        SaveWriter.write(this, file);
    }

    /**
     * Loads a SaveFile from a file.
     *
     * @param file the file to read
     * @return the parsed SaveFile
     * @throws Exception if parsing fails
     */
    public static SaveFile load(File file) throws Exception {
        return SaveParser.parse(file);
    }

    /**
     * Automatically detects the file format and loads a SaveFile.
     *
     * <p>This method inspects the file's binary header to determine
     * whether it is a plain SAVEFILE (.save), compressed (.csave),
     * or encrypted (.esave) file.</p>
     *
     * <p>Detection order:</p>
     * <ul>
     *     <li>ESAVE (encrypted)</li>
     *     <li>GZIP (compressed)</li>
     *     <li>Plain SAVEFILE</li>
     * </ul>
     *
     * @param file     the file to load
     * @param password the password for encrypted files (can be null for others)
     * @return the parsed SaveFile
     * @throws Exception if loading fails or format is invalid
     */
    public static SaveFile loadAuto(File file, char[] password) throws Exception {

        try (FileInputStream fis = new FileInputStream(file)) {

            byte[] header = fis.readNBytes(8);

            if (startsWith(header, "ESAVE".getBytes())) {
                if (password == null) {
                    throw new SaveException("Password required for encrypted file");
                }
                return dev.joshuatic.savefile.encryption.EncryptionHandler.loadEncrypted(file, password);
            }

            if (header.length >= 2 &&
                    header[0] == (byte) 0x1F &&
                    header[1] == (byte) 0x8B) {

                return dev.joshuatic.savefile.compression.CompressionHandler.loadCompressed(file);
            }

            return load(file);
        }
    }

    /**
     * Checks if a byte array starts with a given prefix.
     *
     * @param data the data to check
     * @param prefix the expected prefix
     * @return true if data starts with a prefix
     */
    private static boolean startsWith(byte[] data, byte[] prefix) {
        if (data.length < prefix.length) return false;

        for (int i = 0; i < prefix.length; i++) {
            if (data[i] != prefix[i]) return false;
        }

        return true;
    }
}