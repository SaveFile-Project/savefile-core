package dev.joshuatic.savefile;

import dev.joshuatic.savefile.compression.CompressionHandler;
import dev.joshuatic.savefile.encryption.EncryptionHandler;

import java.io.File;
import java.util.Scanner;

/**
 * Command-line interface for interacting with SAVEFILE files.
 *
 * <p>This CLI allows users to inspect and convert SAVEFILE formats.</p>
 *
 * <p>Supported formats:</p>
 * <ul>
 *     <li>.save (plain text)</li>
 *     <li>.csave (compressed)</li>
 *     <li>.esave (encrypted)</li>
 * </ul>
 *
 * <p>Example usage:</p>
 * <pre>
 * savefile inspect test.save
 * savefile convert test.save test.csave
 * savefile convert test.save test.esave
 * </pre>
 */
public class SaveFileCLI {

    /**
     * Entry point for the CLI.
     *
     * @param args command-line arguments
     * @throws Exception if execution fails
     */
    public static void main(String[] args) throws Exception {

        if (args.length < 1) {
            printUsage();
            return;
        }

        String command = args[0];

        try {
            switch (command) {

                case "inspect" -> {
                    if (args.length < 2) {
                        System.out.println("Missing file");
                        return;
                    }
                    inspect(args[1]);
                }

                case "convert" -> {
                    if (args.length < 3) {
                        System.out.println("Missing input or output file");
                        return;
                    }
                    convert(args[1], args[2]);
                }

                default -> printUsage();
            }

        } catch (SaveException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    /**
     * Prints usage instructions for the CLI.
     */
    private static void printUsage() {
        System.out.println("""
        SaveFile CLI

        Commands:
          inspect <file>
          convert <input> <output>

        Examples:
          savefile inspect test.save
          savefile convert test.save test.csave
          savefile convert test.save test.esave
        """);
    }

    /**
     * Reads a SAVEFILE and prints its contents to the console.
     *
     * @param path the file path
     * @throws Exception if loading fails
     */
    private static void inspect(String path) throws Exception {
        File file = new File(path);

        SaveFile save;

        if (path.endsWith(".esave")) {
            Scanner scanner = new Scanner(System.in);
            System.out.print("Enter password: ");
            String password = scanner.nextLine();

            save = EncryptionHandler.loadEncrypted(file, password.toCharArray());

        } else if (path.endsWith(".csave")) {
            save = CompressionHandler.loadCompressed(file);

        } else {
            save = SaveFile.load(file);
        }

        System.out.println("=== SAVEFILE CONTENT ===");

        for (var section : save.getSections().entrySet()) {
            System.out.println("[" + section.getKey() + "]");

            for (var kv : section.getValue().values.entrySet()) {
                System.out.println(kv.getKey() + "=" + kv.getValue());
            }

            System.out.println();
        }
    }

    /**
     * Converts a SAVEFILE between formats.
     *
     * <p>The output format is determined by the output file extension:</p>
     * <ul>
     *     <li>.save → plain text</li>
     *     <li>.csave → compressed</li>
     *     <li>.esave → encrypted</li>
     * </ul>
     *
     * @param inputPath the input file path
     * @param outputPath the output file path
     * @throws Exception if conversion fails
     */
    private static void convert(String inputPath, String outputPath) throws Exception {

        File input = new File(inputPath);
        File output = new File(outputPath);

        SaveFile save;

        if (inputPath.endsWith(".esave")) {
            Scanner scanner = new Scanner(System.in);
            System.out.print("Enter password: ");
            String password = scanner.nextLine();

            save = EncryptionHandler.loadEncrypted(input, password.toCharArray());
        } else {
            save = SaveFile.loadAuto(input, null);
        }

        // Output format
        if (outputPath.endsWith(".csave")) {
            CompressionHandler.saveCompressed(save, output);

        } else if (outputPath.endsWith(".esave")) {
            Scanner scanner = new Scanner(System.in);
            System.out.print("Enter password: ");
            String password = scanner.nextLine();

            EncryptionHandler.saveEncrypted(save, output, password.toCharArray());

        } else {
            SaveWriter.write(save, output);
        }

        System.out.println("Converted successfully.");
    }
}