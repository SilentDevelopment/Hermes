package io.github.silentdevelopment.hermes.locale;

import io.github.silentdevelopment.hermes.id.LocaleId;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Map;
import java.util.Optional;

public interface LocaleSelectionManager<R> {

    @NotNull Map<R, LocaleId> getAll();

    @Nullable LocaleId get(R r);

    @NotNull Optional<LocaleId> find(R r);

    void put(R r, LocaleId localeId);

    void putAll(@NotNull Map<R, LocaleId> localeIds);

    void remove(R r);

}
