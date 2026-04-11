package dev.joshuatic.savefile.encryption;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.util.Arrays;

/**
 * Represents metadata stored in an encrypted SAVEFILE.
 *
 * <p>This includes:</p>
 * <ul>
 *     <li>Magic bytes to identify the file type</li>
 *     <li>Format version</li>
 *     <li>Salt used for key derivation</li>
 *     <li>Initialization vector (IV) for encryption</li>
 * </ul>
 */
public class EncryptionMetadata {
    public static final byte[] MAGIC = new byte[] {'E','S','A','V','E'};
    public static final int VERSION = 1;

    public byte[] salt;
    public byte[] iv;

    /**
     * Creates a new metadata instance.
     *
     * @param salt the salt used for key derivation
     * @param iv the initialization vector for encryption
     */
    public EncryptionMetadata(byte[] salt, byte[] iv) {
        this.salt = salt;
        this.iv = iv;
    }

    /**
     * Writes metadata to a stream.
     *
     * @param out the output stream
     * @throws Exception if writing fails
     */
    public void write(DataOutputStream out) throws Exception {
        out.write(MAGIC);
        out.writeByte(VERSION);

        out.writeByte(salt.length);
        out.write(salt);

        out.writeByte(iv.length);
        out.write(iv);
    }

    /**
     * Reads metadata from a stream.
     *
     * @param in the input stream
     * @return the parsed EncryptionMetadata
     * @throws Exception if the file is invalid or corrupted
     */
    public static EncryptionMetadata read(DataInputStream in) throws Exception {

        byte[] magic = in.readNBytes(MAGIC.length);
        if (!Arrays.equals(magic, MAGIC)) {
            throw new IllegalArgumentException("Invalid ESAVE file");
        }

        int version = in.readUnsignedByte();
        if (version != VERSION) {
            throw new IllegalArgumentException("Unsupported ESAVE version: " + version);
        }

        int saltLen = in.readUnsignedByte();
        byte[] salt = in.readNBytes(saltLen);

        int ivLen = in.readUnsignedByte();
        byte[] iv = in.readNBytes(ivLen);

        return new EncryptionMetadata(salt, iv);
    }
}