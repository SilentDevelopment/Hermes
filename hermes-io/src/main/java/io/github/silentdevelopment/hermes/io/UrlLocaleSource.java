package io.github.silentdevelopment.hermes.io;

import io.github.silentdevelopment.hermes.source.LocaleSource;

import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public final class UrlLocaleSource implements LocaleSource {

    private final Map<String, URL> entries;

    public UrlLocaleSource(Map<String, URL> entries) {
        Objects.requireNonNull(entries, "entries");

        Map<String, URL> resolved = new LinkedHashMap<>();
        for (Map.Entry<String, URL> entry : entries.entrySet()) {
            String name = Objects.requireNonNull(entry.getKey(), "entry name");
            URL url = Objects.requireNonNull(entry.getValue(), "entry url");

            if (name.isBlank()) {
                throw new IllegalArgumentException("Locale source entry name cannot be blank");
            }

            resolved.put(name, url);
        }

        this.entries = Map.copyOf(resolved);
    }

    @Override
    public List<String> list() {
        return this.entries.keySet().stream().sorted().toList();
    }

    @Override
    public InputStream open(String name) throws IOException {
        Objects.requireNonNull(name, "name");

        URL url = this.entries.get(name);
        if (url == null) {
            throw new IOException("Unknown locale source entry: " + name);
        }

        return url.openStream();
    }

    public Map<String, URL> getEntries() {
        return this.entries;
    }

}