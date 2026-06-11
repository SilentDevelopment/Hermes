package io.github.silentdevelopment.hermes.locale;

import io.github.silentdevelopment.hermes.id.LocaleId;

import java.util.Map;

@FunctionalInterface
public interface LocalePackFactory<T> {

    LocalePack<T> create(LocaleId id, String name, String nativeName, Map<String, T> entries);

}