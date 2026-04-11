package dev.joshuatic.savefile.compression;

import dev.joshuatic.savefile.SaveFile;
import dev.joshuatic.savefile.SaveParser;
import dev.joshuatic.savefile.SaveWriter;

import java.io.*;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/**
 * Handles compression and decompression of SAVEFILE data (.csave).
 *
 * <p>This uses GZIP compression to reduce file size while preserving
 * the original SAVEFILE structure.</p>
 */
public class CompressionHandler {

    /**
     * Compresses and saves a SaveFile to a file.
     *
     * @param save the SaveFile to compress
     * @param file the output file
     * @throws Exception if compression fails
     */
    public static void saveCompressed(SaveFile save, File file) throws Exception {
        try (GZIPOutputStream gzip = new GZIPOutputStream(new FileOutputStream(file));
             BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(gzip))) {

            SaveWriter.write(save, writer);
        }
    }

    /**
     * Loads and decompresses a SaveFile from a file.
     *
     * @param file the compressed file
     * @return the decompressed SaveFile
     * @throws Exception if decompression or parsing fails
     */
    public static SaveFile loadCompressed(File file) throws Exception {
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(new GZIPInputStream(new FileInputStream(file)))
        )) {
            return SaveParser.parse(reader);
        }
    }
}