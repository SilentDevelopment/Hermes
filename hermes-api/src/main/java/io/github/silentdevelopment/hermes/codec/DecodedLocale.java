package io.github.silentdevelopment.hermes.codec;

import io.github.silentdevelopment.hermes.id.LocaleId;

import java.util.Map;
import java.util.Objects;

public final class DecodedLocale {

    private final LocaleId id;
    private final String name;
    private final String nativeName;
    private final Map<String, Object> entries;

    public DecodedLocale(LocaleId id, String name, String nativeName, Map<String, Object> entries) {
        this.id = Objects.requireNonNull(id, "id");
        this.name = name;
        this.nativeName = nativeName;
        this.entries = Map.copyOf(Objects.requireNonNull(entries, "entries"));
    }

    public LocaleId getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public String getNativeName() {
        return this.nativeName;
    }

    public Map<String, Object> getEntries() {
        return this.entries;
    }

}