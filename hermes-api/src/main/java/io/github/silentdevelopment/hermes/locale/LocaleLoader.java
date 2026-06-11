package io.github.silentdevelopment.hermes.locale;

import io.github.silentdevelopment.hermes.id.LocaleId;

import java.io.IOException;
import java.util.Map;

public interface LocaleLoader<T> {

    Map<LocaleId, LocalePack<T>> load() throws IOException;

}
