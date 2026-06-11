package io.github.silentdevelopment.hermes.paper.core.service;

import io.github.silentdevelopment.hermes.id.LocaleId;
import io.github.silentdevelopment.hermes.locale.LocalePack;
import io.github.silentdevelopment.hermes.paper.service.PaperLocaleContext;
import io.github.silentdevelopment.hermes.paper.service.PaperLocaleContextConfiguration;
import io.github.silentdevelopment.hermes.paper.service.PaperLocaleService;
import io.github.silentdevelopment.hermes.service.LocaleContext;
import io.github.silentdevelopment.hermes.core.service.DefaultLocaleService;
import io.github.silentdevelopment.hermes.paper.core.messenger.DefaultPaperMessenger;
import io.github.silentdevelopment.hermes.paper.messenger.PaperMessenger;
import io.github.silentdevelopment.hermes.paper.exception.LocaleInitializationException;
import net.kyori.adventure.text.Component;
import org.bukkit.NamespacedKey;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Collection;
import java.util.Map;
import java.util.Objects;

public class DefaultPaperLocaleService extends DefaultLocaleService implements PaperLocaleService {

    public DefaultPaperLocaleService() {
        super();
    }

    public DefaultPaperLocaleService(Map<String, LocaleContext<?, ?>> map) {
        super(map);
    }

    @Override
    public @NotNull PaperMessenger init(@NotNull JavaPlugin plugin, @NotNull PaperLocaleContextConfiguration configuration) throws LocaleInitializationException {
        Objects.requireNonNull(plugin, "plugin");
        Objects.requireNonNull(configuration, "configuration");

        NamespacedKey namespace = configuration.resolveNamespace(plugin);
        boolean createdContext = false;

        try {
            PaperLocaleContext context = this.getContext(plugin, configuration.getKey());
            if (context == null) {
                context = this.createContext(plugin, configuration);
                createdContext = true;
            }

            context.getLocaleManager().setDefaultLocaleId(configuration.getDefaultLocale());

            Map<LocaleId, LocalePack<Component>> loaded = context.getLocaleLoader().load();
            context.getLocaleManager().register(loaded);

            return new DefaultPaperMessenger(plugin, context);
        } catch (Exception ex) {
            if (createdContext) {
                this.removeContext(namespace);
            }

            throw new LocaleInitializationException("Failed to initialize Hermes for plugin '" + plugin.getName() + "' in namespace '" + namespace + "'", ex);
        }
    }

    @Override
    public @NotNull PaperLocaleContext createContext(@NotNull JavaPlugin plugin, @NotNull PaperLocaleContextConfiguration configuration) {
        Objects.requireNonNull(plugin, "plugin");
        Objects.requireNonNull(configuration, "configuration");

        NamespacedKey namespace = configuration.resolveNamespace(plugin);
        String namespaceValue = namespace.toString();

        if (namespaceValue.isBlank()) {
            throw new IllegalArgumentException("Resolved namespace cannot be blank.");
        }

        if (this.hasContext(namespace)) {
            throw new IllegalArgumentException("Locale context already exists for namespace: " + namespaceValue);
        }

        PaperLocaleContext context = new DefaultPaperLocaleContext(configuration, namespace, configuration.getSelectionManager());
        this.contexts.put(namespaceValue, context);
        return context;
    }

    @Override
    public @Nullable PaperLocaleContext getContext(@NotNull NamespacedKey namespace) {
        LocaleContext<?, ?> context = super.getContext(Objects.requireNonNull(namespace, "namespace").toString());
        if (context == null) {
            return null;
        }

        return (PaperLocaleContext) context;
    }

    @Override
    public @Nullable PaperLocaleContext getContext(@NotNull JavaPlugin plugin, @NotNull String key) {
        return this.getContext(new NamespacedKey(Objects.requireNonNull(plugin, "plugin"), normalizeKey(key)));
    }

    @Override
    public boolean hasContext(@NotNull NamespacedKey namespace) {
        return super.hasContext(Objects.requireNonNull(namespace, "namespace").toString());
    }

    @Override
    public boolean hasContext(@NotNull JavaPlugin plugin, @NotNull String key) {
        return this.hasContext(new NamespacedKey(Objects.requireNonNull(plugin, "plugin"), normalizeKey(key)));
    }

    @Override
    public void removeContext(@NotNull NamespacedKey namespace) {
        super.removeContext(Objects.requireNonNull(namespace, "namespace").toString());
    }

    @Override
    public void removeContext(@NotNull JavaPlugin plugin, @NotNull String key) {
        this.removeContext(new NamespacedKey(Objects.requireNonNull(plugin, "plugin"), normalizeKey(key)));
    }

    @Override
    public @NotNull Collection<PaperLocaleContext> getPaperContexts() {
        return super.getContexts().stream().map(PaperLocaleContext.class::cast).toList();
    }

    private static @NotNull String normalizeKey(@NotNull String key) {
        String normalized = Objects.requireNonNull(key, "key").trim();
        if (normalized.isEmpty()) {
            throw new IllegalArgumentException("Context key cannot be blank.");
        }

        return normalized;
    }
}