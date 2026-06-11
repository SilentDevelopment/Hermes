package io.github.silentdevelopment.hermes.paper.core.service;

import io.github.silentdevelopment.hermes.core.service.DefaultLocaleContext;
import io.github.silentdevelopment.hermes.core.service.DefaultLocaleContextConfiguration;
import io.github.silentdevelopment.hermes.paper.locale.PaperLocaleLoader;
import io.github.silentdevelopment.hermes.paper.locale.PaperLocaleManager;
import io.github.silentdevelopment.hermes.paper.locale.PaperSelectionManager;
import io.github.silentdevelopment.hermes.paper.service.PaperLocaleContext;
import io.github.silentdevelopment.hermes.paper.service.PaperLocaleContextConfiguration;
import io.github.silentdevelopment.hermes.service.LocaleContextConfiguration;
import net.kyori.adventure.text.Component;
import org.bukkit.NamespacedKey;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;
import java.util.UUID;

public final class DefaultPaperLocaleContext extends DefaultLocaleContext<Component, UUID> implements PaperLocaleContext {

    private final NamespacedKey namespaceKey;

    public DefaultPaperLocaleContext(@NotNull JavaPlugin plugin, @NotNull PaperLocaleContextConfiguration configuration, @NotNull PaperSelectionManager selectionManager) {
        this(configuration, configuration.resolveNamespace(plugin), selectionManager);
    }

    public DefaultPaperLocaleContext(@NotNull PaperLocaleContextConfiguration configuration, @NotNull NamespacedKey namespaceKey, @NotNull PaperSelectionManager selectionManager) {
        super(resolveConfiguration(configuration, namespaceKey, selectionManager));
        this.namespaceKey = Objects.requireNonNull(namespaceKey, "namespaceKey");
    }

    private static @NotNull LocaleContextConfiguration<Component, UUID> resolveConfiguration(@NotNull PaperLocaleContextConfiguration configuration, @NotNull NamespacedKey namespaceKey, @NotNull PaperSelectionManager selectionManager) {
        Objects.requireNonNull(configuration, "configuration");
        Objects.requireNonNull(namespaceKey, "namespaceKey");
        Objects.requireNonNull(selectionManager, "selectionManager");

        return new DefaultLocaleContextConfiguration<>(
                namespaceKey.toString(),
                configuration.getDefaultLocale(),
                configuration.getLocaleLoader(),
                configuration.getLocaleManager(),
                selectionManager
        );
    }

    @Override
    public @NotNull PaperLocaleManager getLocaleManager() {
        return (PaperLocaleManager) super.getLocaleManager();
    }

    @Override
    public @NotNull PaperLocaleLoader getLocaleLoader() {
        return (PaperLocaleLoader) super.getLocaleLoader();
    }

    @Override
    public @NotNull PaperSelectionManager getSelectionManager() {
        return (PaperSelectionManager) super.getSelectionManager();
    }

    @Override
    public @NotNull NamespacedKey getNamespaceKey() {
        return this.namespaceKey;
    }
}