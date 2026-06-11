package io.github.silentdevelopment.hermes.core.service;

import io.github.silentdevelopment.hermes.service.LocaleContext;
import io.github.silentdevelopment.hermes.service.LocaleContextConfiguration;
import io.github.silentdevelopment.hermes.service.LocaleService;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DefaultLocaleService implements LocaleService {

    protected final Map<String, LocaleContext<?, ?>> contexts;

    public DefaultLocaleService(Map<String, LocaleContext<?, ?>> map) {
        this.contexts = map;
    }

    public DefaultLocaleService() {
        this(new HashMap<>());
    }

    @Override
    public @NotNull <T, R> LocaleContext<T, R> createContext(@NotNull LocaleContextConfiguration<T, R> configuration) {
        String namespace = configuration.getNamespace();

        if (namespace.isBlank()) {
            throw new IllegalArgumentException("Namespace cannot be blank.");
        }

        if (this.contexts.containsKey(namespace)) {
            throw new IllegalArgumentException("Locale context already exists for namespace: " + namespace);
        }

        LocaleContext<T, R> context = new DefaultLocaleContext<>(configuration);
        this.contexts.put(namespace, context);
        return context;
    }

    @Override
    public boolean hasContext(@NotNull String namespace) {
        return this.contexts.containsKey(namespace);
    }

    @Override
    public @Nullable LocaleContext<?, ?> getContext(@NotNull String namespace) {
        return this.contexts.get(namespace);
    }

    @Override
    public @NotNull Collection<LocaleContext<?, ?>> getContexts() {
        return List.copyOf(this.contexts.values());
    }

    @Override
    public void removeContext(@NotNull String namespace) {
        this.contexts.remove(namespace);
    }

}
