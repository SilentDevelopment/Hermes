package io.github.silentdevelopment.hermes.codec.yaml;

import io.github.silentdevelopment.hermes.codec.DecodedLocale;
import io.github.silentdevelopment.hermes.codec.LocaleDecoder;
import io.github.silentdevelopment.hermes.id.LocaleId;
import org.yaml.snakeyaml.Yaml;

import java.io.IOException;
import java.io.InputStream;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

public final class YamlLocaleDecoder implements LocaleDecoder {

    private static final String META_BLOCK = "__meta";
    private static final String META_ID = "id";
    private static final String META_NAME = "name";
    private static final String META_NATIVE_NAME = "nativeName";

    private final Yaml yaml;

    public YamlLocaleDecoder(Yaml yaml) {
        this.yaml = Objects.requireNonNull(yaml, "yaml");
    }

    @Override
    public DecodedLocale decode(InputStream input, String sourceName) throws IOException {
        Objects.requireNonNull(input, "input");
        Objects.requireNonNull(sourceName, "sourceName");

        Object loaded = this.yaml.load(input);
        if (loaded == null) {
            throw new IOException("Locale file is empty: " + sourceName);
        }

        if (!(loaded instanceof Map<?, ?> root)) {
            throw new IOException("Locale file root must be a map: " + sourceName);
        }

        Map<?, ?> meta = getMetaBlock(root, sourceName);

        String idValue = getString(meta.get(META_ID));
        String name = getString(meta.get(META_NAME));
        String nativeName = getString(meta.get(META_NATIVE_NAME));

        if (idValue == null || idValue.isBlank()) {
            idValue = deriveIdFromSourceName(sourceName);
        }

        LocaleId localeId = LocaleId.of(idValue);

        Map<String, Object> entries = new LinkedHashMap<>();
        flattenInto(entries, "", root, true);

        return new DecodedLocale(localeId, name, nativeName, entries);
    }

    private Map<?, ?> getMetaBlock(Map<?, ?> root, String sourceName) throws IOException {
        Object meta = root.get(META_BLOCK);
        if (meta == null) {
            return Map.of();
        }

        if (!(meta instanceof Map<?, ?> metaMap)) {
            throw new IOException("Locale metadata block '" + META_BLOCK + "' must be a map: " + sourceName);
        }

        return metaMap;
    }

    private void flattenInto(Map<String, Object> output, String prefix, Map<?, ?> map, boolean root) throws IOException {
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            Object rawKey = entry.getKey();
            if (rawKey == null) {
                continue;
            }

            String key = String.valueOf(rawKey);

            if (root && isMetadataKey(key)) {
                continue;
            }

            Object value = entry.getValue();
            String fullKey = prefix.isEmpty() ? key : prefix + "." + key;

            if (value instanceof Map<?, ?> nestedMap) {
                flattenInto(output, fullKey, nestedMap, false);
            } else {
                output.put(fullKey, value);
            }
        }
    }

    private boolean isMetadataKey(String key) {
        return META_BLOCK.equals(key);
    }

    private String deriveIdFromSourceName(String sourceName) {
        String normalized = sourceName.replace('\\', '/');
        int slash = normalized.lastIndexOf('/');
        String fileName;
        if (slash >= 0) {
            fileName = normalized.substring(slash + 1);
        } else {
            fileName = normalized;
        }

        int dot = fileName.lastIndexOf('.');
        if (dot > 0) {
            return fileName.substring(0, dot);
        }

        return fileName;
    }

    private String getString(Object value) {
        if (value == null) {
            return null;
        }
        return String.valueOf(value);
    }
}