package dev.joshuatic.savefile;

import java.io.*;
import java.util.Map;

/**
 * Writes SaveFile data to files or character streams.
 *
 * <p>This class serializes SaveFile objects into the SAVEFILE v1 format.</p>
 *
 * <p>Supports writing to any {@link Writer}, allowing integration with
 * compression and encryption systems.</p>
 */
public class SaveWriter {

    /**
     * Writes a SaveFile to a file.
     *
     * @param save the SaveFile to write
     * @param file the file to write to
     * @throws Exception if writing fails
     */
    public static void write(SaveFile save, File file) throws Exception {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            write(save, writer);
        }
    }

    /**
     * Writes a SaveFile to a Writer.
     *
     * @param save the SaveFile to write
     * @param writer the output writer
     * @throws Exception if writing fails
     */
    public static void write(SaveFile save, Writer writer) throws Exception {

        writer.write("SAVEFILE v1\n\n");

        for (Map.Entry<String, Section> entry : save.getSections().entrySet()) {

            String sectionName = entry.getKey();
            Section section = entry.getValue();

            writer.write("[" + sectionName + "]\n");

            for (Map.Entry<String, String> kv : section.values.entrySet()) {
                writer.write(kv.getKey() + "=" + kv.getValue() + "\n");
            }

            writer.write("\n");
        }

        writer.flush();
    }
}