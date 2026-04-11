package dev.joshuatic.savefile.encryption;

import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;

/**
 * Handles password-based key derivation for encryption.
 *
 * <p>This uses PBKDF2 with HmacSHA256 to derive a secure AES key
 * from a user-provided password and salt.</p>
 */
public class KeyDerivation {
    private static final String ALGO = "PBKDF2WithHmacSHA256";
    private static final int ITERATIONS = 120_000;
    private static final int KEY_LENGTH = 256;

    /**
     * Derives an AES key from a password and salt.
     *
     * @param password the input password
     * @param salt the salt value
     * @return the derived SecretKey
     * @throws Exception if key derivation fails
     */
    public static SecretKey deriveKey(char[] password, byte[] salt) throws Exception {
        PBEKeySpec spec = new PBEKeySpec(password, salt, ITERATIONS, KEY_LENGTH);
        SecretKeyFactory factory = SecretKeyFactory.getInstance(ALGO);

        byte[] keyBytes = factory.generateSecret(spec).getEncoded();
        spec.clearPassword();

        return new SecretKeySpec(keyBytes, "AES");
    }
}