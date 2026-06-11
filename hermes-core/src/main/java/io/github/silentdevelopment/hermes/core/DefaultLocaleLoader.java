package io.github.silentdevelopment.hermes.core;


import io.github.silentdevelopment.hermes.codec.DecodedLocale;
import io.github.silentdevelopment.hermes.codec.LocaleDecoder;
import io.github.silentdevelopment.hermes.id.LocaleId;
import io.github.silentdevelopment.hermes.locale.LocaleLoader;
import io.github.silentdevelopment.hermes.locale.LocalePack;
import io.github.silentdevelopment.hermes.locale.LocalePackFactory;
import io.github.silentdevelopment.hermes.source.LocaleSource;

import java.io.IOException;
import java.io.InputStream;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;

public class DefaultLocaleLoader<T> implements LocaleLoader<T> {

    private final LocaleSource source;
    private final LocaleDecoder decoder;
    private final Function<Object, T> valueMapper;
    private final LocalePackFactory<T> packFactory;

    public DefaultLocaleLoader(
            LocaleSource source,
            LocaleDecoder decoder,
            Function<Object, T> valueMapper,
            LocalePackFactory<T> packFactory
    ) {
        this.source = Objects.requireNonNull(source, "source");
        this.decoder = Objects.requireNonNull(decoder, "decoder");
        this.valueMapper = Objects.requireNonNull(valueMapper, "valueMapper");
        this.packFactory = Objects.requireNonNull(packFactory, "packFactory");
    }

    @Override
    public Map<LocaleId, LocalePack<T>> load() throws IOException {
        Map<LocaleId, LocalePack<T>> result = new LinkedHashMap<>();

        for (String entryName : this.source.list()) {
            try (InputStream input = this.source.open(entryName)) {
                DecodedLocale decoded = this.decoder.decode(input, entryName);

                Map<String, T> mappedEntries = new LinkedHashMap<>();
                for (Map.Entry<String, Object> entry : decoded.getEntries().entrySet()) {
                    String key = entry.getKey();
                    Object rawValue = entry.getValue();

                    T mappedValue = this.valueMapper.apply(rawValue);
                    mappedEntries.put(key, mappedValue);
                }

                if (result.containsKey(decoded.getId())) {
                    throw new IOException("Duplicate locale id detected: " + decoded.getId() + " from source " + entryName);
                }

                LocalePack<T> pack = this.packFactory.create(
                        decoded.getId(),
                        decoded.getName(),
                        decoded.getNativeName(),
                        mappedEntries
                );

                result.put(decoded.getId(), pack);
            }
        }

        return result;
    }

}