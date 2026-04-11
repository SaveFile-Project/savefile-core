package dev.joshuatic.savefile;

import dev.joshuatic.savefile.compression.CompressionHandler;
import dev.joshuatic.savefile.encryption.EncryptionHandler;

import java.io.File;

/**
 * Test entry point for generating and validating SAVEFILE formats.
 *
 * <p>This class demonstrates:</p>
 * <ul>
 *     <li>Creating a SaveFile</li>
 *     <li>Writing .save, .csave, and .esave files</li>
 *     <li>Reading them back</li>
 *     <li>Verifying correctness</li>
 * </ul>
 */
public class Main {

    /**
     * Runs a full test cycle of SAVEFILE:
     * <ul>
     *     <li>Creates test data</li>
     *     <li>Writes all formats</li>
     *     <li>Reads them back</li>
     *     <li>Prints verification output</li>
     * </ul>
     *
     * @param args unused
     * @throws Exception if any step fails
     */
    public static void main(String[] args) throws Exception {

        SaveFile save = new SaveFile();

        // ==============================
        // Create Test Data
        // ==============================

        save.set("player", "name", "TestUser");
        save.set("player", "health", "20");
        save.set("player", "xp", "150");

        save.set("world", "seed", "123456");
        save.set("world", "time", "6000");

        save.set("inventory", "slot1", "iron_sword");
        save.set("inventory", "slot2", "apple");

        // ==============================
        // Define Output Files
        // ==============================

        File plain = new File("test.save");
        File compressed = new File("test.csave");
        File encrypted = new File("test.esave");

        char[] password = "supersecurepassword".toCharArray();

        // ==============================
        // Write Files
        // ==============================

        SaveWriter.write(save, plain);
        CompressionHandler.saveCompressed(save, compressed);
        EncryptionHandler.saveEncrypted(save, encrypted, password.clone());

        // ==============================
        // Read Files Back
        // ==============================

        SaveFile a = SaveFile.loadAuto(plain, null);
        SaveFile b = SaveFile.loadAuto(compressed, null);
        SaveFile c = SaveFile.loadAuto(encrypted, password);

        // ==============================
        // Verification Output
        // ==============================

        System.out.println("Plain:      " + a.get("player", "name"));
        System.out.println("Compressed: " + b.get("player", "name"));
        System.out.println("Encrypted:  " + c.get("player", "name"));

        System.out.println("Done.");
    }
}