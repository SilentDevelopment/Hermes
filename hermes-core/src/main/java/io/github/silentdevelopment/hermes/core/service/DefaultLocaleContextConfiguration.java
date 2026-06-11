package io.github.silentdevelopment.hermes.core.service;

import io.github.silentdevelopment.hermes.id.LocaleId;
import io.github.silentdevelopment.hermes.locale.LocaleLoader;
import io.github.silentdevelopment.hermes.locale.LocaleManager;
import io.github.silentdevelopment.hermes.locale.LocaleSelectionManager;
import io.github.silentdevelopment.hermes.service.LocaleContextConfiguration;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;

public class DefaultLocaleContextConfiguration<T,R> implements LocaleContextConfiguration<T,R> {

    private final String namespace;
    private final LocaleId defaultLocale;
    private final LocaleLoader<T> localeLoader;
    private final LocaleManager<T> localeManager;
    private final LocaleSelectionManager<R> selectionManager;

    public DefaultLocaleContextConfiguration(
            @NotNull String namespace,
            @NotNull LocaleId defaultLocale,
            @NotNull LocaleLoader<T> localeLoader,
            @NotNull LocaleManager<T> localeManager,
            @NotNull LocaleSelectionManager<R> selectionManager
    ) {
        this.namespace = Objects.requireNonNull(namespace, "namespace");
        this.defaultLocale = Objects.requireNonNull(defaultLocale, "defaultLocale");
        this.localeLoader = Objects.requireNonNull(localeLoader, "localeLoader");
        this.localeManager = Objects.requireNonNull(localeManager, "localeManager");
        this.selectionManager = Objects.requireNonNull(selectionManager, "selectionManager");
    }

    public static <T, R> @NotNull Builder<T, R> builder() {
        return new Builder<>();
    }

    public @NotNull String getNamespace() {
        return this.namespace;
    }

    public @NotNull LocaleId getDefaultLocale() {
        return this.defaultLocale;
    }

    public @NotNull LocaleLoader<T> getLocaleLoader() {
        return this.localeLoader;
    }

    public @NotNull LocaleManager<T> getLocaleManager() {
        return this.localeManager;
    }

    public @NotNull LocaleSelectionManager<R> getSelectionManager() {
        return this.selectionManager;
    }

    public static class Builder<T, R> {

        protected String namespace;
        protected LocaleId defaultLocale;
        protected LocaleLoader<T> localeLoader;
        protected LocaleManager<T> localeManager;
        protected LocaleSelectionManager<R> selectionManager;

        protected Builder() {}

        public @NotNull Builder<T, R> namespace(@NotNull String namespace) {
            this.namespace = Objects.requireNonNull(namespace, "namespace");
            return this;
        }

        public @NotNull Builder<T, R> defaultLocale(@NotNull LocaleId defaultLocale) {
            this.defaultLocale = Objects.requireNonNull(defaultLocale, "defaultLocale");
            return this;
        }

        public @NotNull Builder<T, R> localeLoader(@NotNull LocaleLoader<T> localeLoader) {
            this.localeLoader = Objects.requireNonNull(localeLoader, "localeLoader");
            return this;
        }

        public @NotNull Builder<T, R> localeManager(@NotNull LocaleManager<T> localeManager) {
            this.localeManager = Objects.requireNonNull(localeManager, "localeManager");
            return this;
        }

        public @NotNull Builder<T, R> selectionManager(@NotNull LocaleSelectionManager<R> selectionManager) {
            this.selectionManager = Objects.requireNonNull(selectionManager, "selectionManager");
            return this;
        }

        public @NotNull LocaleContextConfiguration<T, R> build() {
            this.localeManager.setDefaultLocaleId(this.defaultLocale);
            return new DefaultLocaleContextConfiguration<>(
                    Objects.requireNonNull(this.namespace, "namespace"),
                    Objects.requireNonNull(this.defaultLocale, "defaultLocale"),
                    Objects.requireNonNull(this.localeLoader, "localeLoader"),
                    Objects.requireNonNull(this.localeManager, "localeManager"),
                    Objects.requireNonNull(this.selectionManager, "selectionManager")
            );
        }
    }

}
