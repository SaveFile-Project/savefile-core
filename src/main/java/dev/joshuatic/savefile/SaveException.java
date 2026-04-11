package dev.joshuatic.savefile;

/**
 * Exception thrown when a SAVEFILE cannot be parsed or processed.
 *
 * <p>This is typically used for format errors, invalid structure,
 * or unsupported versions.</p>
 */
public class SaveException extends Exception {
    /**
     * Creates a new SaveException with a message.
     *
     * @param message the error message
     */
    public SaveException(String message) {
        super(message);
    }
}