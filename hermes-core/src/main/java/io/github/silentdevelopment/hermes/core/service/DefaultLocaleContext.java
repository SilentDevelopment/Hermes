package io.github.silentdevelopment.hermes.core.service;

import io.github.silentdevelopment.hermes.id.LocaleId;
import io.github.silentdevelopment.hermes.locale.LocaleLoader;
import io.github.silentdevelopment.hermes.locale.LocaleManager;
import io.github.silentdevelopment.hermes.locale.LocaleSelectionManager;
import io.github.silentdevelopment.hermes.service.LocaleContext;
import io.github.silentdevelopment.hermes.service.LocaleContextConfiguration;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;

public class DefaultLocaleContext<T, K> implements LocaleContext<T, K> {

    private final String key;
    private final LocaleId defaultLocale;
    private final LocaleLoader<T> localeLoader;
    private final LocaleManager<T> localeManager;
    private final LocaleSelectionManager<K> selectionManager;

    public DefaultLocaleContext(LocaleContextConfiguration<T, K> configuration) {
        Objects.requireNonNull(configuration, "configuration");
        this.key = Objects.requireNonNull(configuration.getNamespace(), "key");
        this.defaultLocale = Objects.requireNonNull(configuration.getDefaultLocale(), "defaultLocale");
        this.localeLoader = Objects.requireNonNull(configuration.getLocaleLoader(), "localeLoader");
        this.localeManager = Objects.requireNonNull(configuration.getLocaleManager(), "localeManager");
        this.selectionManager = Objects.requireNonNull(configuration.getSelectionManager(), "selectionManager");
    }

    @Override
    public @NotNull String getKey() {
        return this.key;
    }

    @Override
    public @NotNull LocaleId getDefaultLocale() {
        return this.defaultLocale;
    }

    @Override
    public @NotNull LocaleLoader<T> getLocaleLoader() {
        return this.localeLoader;
    }

    @Override
    public @NotNull LocaleManager<T> getLocaleManager() {
        return this.localeManager;
    }

    @Override
    public @NotNull LocaleSelectionManager<K> getSelectionManager() {
        return this.selectionManager;
    }

}