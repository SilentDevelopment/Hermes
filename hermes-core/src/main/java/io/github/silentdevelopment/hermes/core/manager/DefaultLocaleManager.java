package io.github.silentdevelopment.hermes.core.manager;

import io.github.silentdevelopment.hermes.id.LocaleId;
import io.github.silentdevelopment.hermes.locale.LocaleManager;
import io.github.silentdevelopment.hermes.locale.LocalePack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.*;

public class DefaultLocaleManager<T> implements LocaleManager<T> {

    private LocaleId defaultLocale;
    private final Map<LocaleId, LocalePack<T>> locales;

    public DefaultLocaleManager(@Nullable Map<LocaleId, LocalePack<T>> locales) {
        this.locales = Objects.requireNonNullElseGet(locales, HashMap::new);
    }

    public DefaultLocaleManager() {
        this(null);
    }

    @Override
    public void register(@NotNull LocalePack<T> locale) {
        this.locales.put(locale.getId(), locale);
    }

    @Override
    public void register(Map<LocaleId, LocalePack<T>> locales) {
        this.locales.putAll(locales);
    }

    @Override
    public @NotNull Map<LocaleId, LocalePack<T>> getAvailableLocales() {
        return Collections.unmodifiableMap(this.locales);
    }

    @Override
    public @Nullable LocalePack<T> getLocale(@NotNull LocaleId localeId) {
        return getAvailableLocales().get(localeId);
    }

    @Override
    public @NotNull Optional<LocalePack<T>> findLocale(LocaleId localeId) {
        return Optional.ofNullable(getAvailableLocales().get(localeId));
    }

    public @Nullable LocaleId getDefaultLocaleId() {
        return defaultLocale;
    }

    public void setDefaultLocaleId(@NotNull LocaleId defaultLocale) {
        this.defaultLocale = defaultLocale;
    }

}