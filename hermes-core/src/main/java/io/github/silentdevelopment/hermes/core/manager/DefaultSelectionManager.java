package io.github.silentdevelopment.hermes.core.manager;

import io.github.silentdevelopment.hermes.id.LocaleId;
import io.github.silentdevelopment.hermes.locale.LocaleSelectionManager;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public abstract class DefaultSelectionManager<R> implements LocaleSelectionManager<R> {

    private final Map<R, LocaleId> selections;

    public DefaultSelectionManager(Map<R, LocaleId> selections) {
        this.selections = selections;
    }

    public DefaultSelectionManager() {
        this(new HashMap<>());
    }

    @Override
    public @NotNull Map<R, LocaleId> getAll() {
        return Collections.unmodifiableMap(this.selections);
    }

    @Override
    public @Nullable LocaleId get(R r) {
        return getAll().get(r);
    }

    @Override
    public @NotNull Optional<LocaleId> find(R r) {
        return Optional.ofNullable(getAll().get(r));
    }

    @Override
    public void put(R r, LocaleId localeId) {
        this.selections.put(r, localeId);
    }

    @Override
    public void putAll(@NotNull Map<R, LocaleId> localeIds) {
        this.selections.putAll(localeIds);
    }

    @Override
    public void remove(R r) {
        this.selections.remove(r);
    }

}