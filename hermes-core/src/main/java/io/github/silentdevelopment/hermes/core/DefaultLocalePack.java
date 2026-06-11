package io.github.silentdevelopment.hermes.core;

import io.github.silentdevelopment.hermes.id.LocaleId;
import io.github.silentdevelopment.hermes.locale.LocalePack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Map;
import java.util.Optional;

public class DefaultLocalePack<T> implements LocalePack<T> {

    private final LocaleId localeId;
    private final String name;
    private final String nativeName;
    private final Map<String, T> data;

    public DefaultLocalePack(LocaleId localeId, String name, String nativeName, Map<String, T> data) {
        this.localeId = localeId;
        this.name = name;
        this.nativeName = nativeName;
        this.data = data;
    }

    @Override
    public LocaleId getId() {
        return this.localeId;
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public String getNativeName() {
        return this.nativeName;
    }

    @Override
    public Map<String, T> getData() {
        return this.data;
    }

    @Override
    public @Nullable T getEntry(String key) {
        return getData().get(key);
    }

    @Override
    public @NotNull Optional<T> findEntry(String key) {
        return Optional.ofNullable(getEntry(key));
    }

}