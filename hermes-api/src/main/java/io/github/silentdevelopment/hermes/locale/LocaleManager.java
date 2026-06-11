package io.github.silentdevelopment.hermes.locale;

import io.github.silentdevelopment.hermes.id.LocaleId;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Map;
import java.util.Optional;

public interface LocaleManager<T> {

    void register(@NotNull LocalePack<T> locale);

    void register(Map<LocaleId, LocalePack<T>> locales);

    @NotNull Map<LocaleId, LocalePack<T>> getAvailableLocales();

    @Nullable LocalePack<T> getLocale(LocaleId localeId);

    @NotNull Optional<LocalePack<T>> findLocale(LocaleId localeId);

    @Nullable LocaleId getDefaultLocaleId();

    void setDefaultLocaleId(@NotNull LocaleId defaultLocale);

}
