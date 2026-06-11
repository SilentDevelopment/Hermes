package io.github.silentdevelopment.hermes.paper.exception;

/**
 * Thrown when a plugin cannot initialize successfully.
 */
public final class LocaleInitializationException extends RuntimeException {

    /**
     * Creates a new initialization exception with a message only.
     *
     * @param message human-readable description of the initialization failure
     */
    public LocaleInitializationException(String message) {
        super(message);
    }

    /**
     * Creates a new initialization exception with a message and root cause.
     *
     * @param message human-readable description of the initialization failure
     * @param cause the original exception that caused initialization to fail
     */
    public LocaleInitializationException(String message, Throwable cause) {
        super(message, cause);
    }

}