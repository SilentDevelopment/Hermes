package io.github.silentdevelopment.hermes.paper.core.service;

import io.github.silentdevelopment.hermes.id.LocaleId;
import io.github.silentdevelopment.hermes.paper.locale.PaperLocaleLoader;
import io.github.silentdevelopment.hermes.paper.locale.PaperLocaleManager;
import io.github.silentdevelopment.hermes.paper.locale.PaperSelectionManager;
import io.github.silentdevelopment.hermes.paper.service.PaperLocaleContextConfiguration;
import org.bukkit.NamespacedKey;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Objects;

public final class DefaultPaperLocaleContextConfiguration implements PaperLocaleContextConfiguration {

    private final String key;
    private final LocaleId defaultLocale;
    private final LocaleId consoleLocale;
    private final PaperLocaleLoader localeLoader;
    private final PaperLocaleManager localeManager;
    private final PaperSelectionManager selectionManager;

    public DefaultPaperLocaleContextConfiguration(String key, LocaleId defaultLocale, LocaleId consoleLocale, PaperLocaleLoader localeLoader, PaperLocaleManager localeManager, PaperSelectionManager selectionManager) {
        this.key = normalizeKey(key);
        this.defaultLocale = Objects.requireNonNull(defaultLocale, "defaultLocale");
        this.consoleLocale = consoleLocale;
        this.localeLoader = Objects.requireNonNull(localeLoader, "localeLoader");
        this.localeManager = Objects.requireNonNull(localeManager, "localeManager");
        this.selectionManager = Objects.requireNonNull(selectionManager, "selectionManager");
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
    public @Nullable LocaleId getConsoleLocale() {
        return this.consoleLocale;
    }

    @Override
    public @NotNull PaperLocaleLoader getLocaleLoader() {
        return this.localeLoader;
    }

    @Override
    public @NotNull PaperLocaleManager getLocaleManager() {
        return this.localeManager;
    }

    @Override
    public @NotNull PaperSelectionManager getSelectionManager() {
        return selectionManager;
    }

    @Override
    public @NotNull NamespacedKey resolveNamespace(@NotNull JavaPlugin plugin) {
        Objects.requireNonNull(plugin, "plugin");
        return new NamespacedKey(plugin, this.key);
    }

    private static @NotNull String normalizeKey(@NotNull String key) {
        String normalized = Objects.requireNonNull(key, "key").trim();
        if (normalized.isEmpty()) {
            throw new IllegalArgumentException("Context key cannot be blank.");
        }
        return normalized;
    }

}