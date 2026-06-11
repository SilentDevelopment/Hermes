package io.github.silentdevelopment.hermes.paper.locale;

import io.github.silentdevelopment.hermes.id.LocaleId;
import io.github.silentdevelopment.hermes.locale.LocaleSelectionManager;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;
import java.util.UUID;

public interface PaperSelectionManager extends LocaleSelectionManager<UUID> {

    @Nullable LocaleId getOverride(UUID uniqueId);

    @NotNull Optional<LocaleId> findOverride(UUID uniqueId);

    void putOverride(UUID uniqueId, LocaleId localeId);

    void removeOverride(UUID uniqueId);

}