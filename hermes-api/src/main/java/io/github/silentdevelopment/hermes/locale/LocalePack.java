package io.github.silentdevelopment.hermes.locale;

import io.github.silentdevelopment.hermes.id.LocaleId;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Map;
import java.util.Optional;

/**
 * Locale containing all relevant messages with a specific type.
 *
 * @param <T> The type of the messages.
 */
public interface LocalePack<T> {

    /**
     * The id of the locale.
     */
    LocaleId getId();

    /**
     * The <bold>English</bold> name of the locale.
     */
    String getName();

    /**
     * The <bold>native</bold> name of the locale in the native language.
     */
    String getNativeName();

    /**
     * Map containing all message entries tied to their respective keys.
     */
    Map<String, T> getData();

    /**
     * Get a specific message entry by its key.
     *
     * @param key The message key.
     */
    @Nullable T getEntry(String key);

    /**
     * Find a specific message entry by its key.
     *
     * @param key Message key.
     * @return Optional message.
     */
    @NotNull Optional<T> findEntry(String key);

}
