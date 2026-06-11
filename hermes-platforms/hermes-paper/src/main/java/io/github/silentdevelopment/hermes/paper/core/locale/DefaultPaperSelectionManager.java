package io.github.silentdevelopment.hermes.paper.core.locale;

import io.github.silentdevelopment.hermes.id.LocaleId;
import io.github.silentdevelopment.hermes.paper.locale.PaperSelectionManager;
import io.papermc.paper.persistence.PersistentDataContainerView;
import org.bukkit.Bukkit;
import org.bukkit.NamespacedKey;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * Default Paper-specific implementation of a locale selection manager.
 * <br>
 * Selection data is stored in the {@link PersistentDataContainer} of {@link Player players}.
 * <br>
 * Retrieved values should be treated as non-authoritative and should not be cached long-term.
 * Always read a fresh value when it is needed.
 */
public final class DefaultPaperSelectionManager implements PaperSelectionManager {

    private static final NamespacedKey GLOBAL_KEY = new NamespacedKey("hermes", "locale");

    private final NamespacedKey overrideKey;

    public DefaultPaperSelectionManager(@NotNull NamespacedKey overrideKey) {
        this.overrideKey = Objects.requireNonNull(overrideKey, "overrideKey");
    }

    @Override
    public @Nullable LocaleId get(UUID uniqueId) {
        Objects.requireNonNull(uniqueId, "uniqueId");

        OfflinePlayer offlinePlayer = Bukkit.getOfflinePlayer(uniqueId);
        PersistentDataContainerView container = offlinePlayer.getPersistentDataContainer();

        String raw = container.get(GLOBAL_KEY, PersistentDataType.STRING);
        if (raw == null || raw.isBlank()) {
            return null;
        }

        return parseLocaleId(raw);
    }

    @Override
    public @NotNull Optional<LocaleId> find(UUID uniqueId) {
        return Optional.ofNullable(this.get(uniqueId));
    }

    @Override
    public @Nullable LocaleId getOverride(UUID uniqueId) {
        Objects.requireNonNull(uniqueId, "uniqueId");

        OfflinePlayer offlinePlayer = Bukkit.getOfflinePlayer(uniqueId);
        PersistentDataContainerView container = offlinePlayer.getPersistentDataContainer();

        String raw = container.get(this.overrideKey, PersistentDataType.STRING);
        if (raw == null || raw.isBlank()) {
            return null;
        }

        return parseLocaleId(raw);
    }

    @Override
    public @NotNull Optional<LocaleId> findOverride(UUID uniqueId) {
        return Optional.ofNullable(this.getOverride(uniqueId));
    }

    @Override
    public void put(UUID uniqueId, LocaleId localeId) {
        Objects.requireNonNull(uniqueId, "uniqueId");
        Objects.requireNonNull(localeId, "localeId");

        Player player = Bukkit.getPlayer(uniqueId);
        if (player == null) {
            throw new IllegalStateException("Cannot write global locale for offline player " + uniqueId);
        }

        PersistentDataContainer container = player.getPersistentDataContainer();
        container.set(GLOBAL_KEY, PersistentDataType.STRING, localeId.value());
    }

    @Override
    public void putOverride(UUID uniqueId, LocaleId localeId) {
        Objects.requireNonNull(uniqueId, "uniqueId");
        Objects.requireNonNull(localeId, "localeId");

        Player player = Bukkit.getPlayer(uniqueId);
        if (player == null) {
            throw new IllegalStateException("Cannot write plugin override locale for offline player " + uniqueId);
        }

        PersistentDataContainer container = player.getPersistentDataContainer();
        container.set(this.overrideKey, PersistentDataType.STRING, localeId.value());
    }

    @Override
    public void remove(UUID uniqueId) {
        Objects.requireNonNull(uniqueId, "uniqueId");

        Player player = Bukkit.getPlayer(uniqueId);
        if (player == null) {
            throw new IllegalStateException("Cannot remove global locale for offline player " + uniqueId);
        }

        PersistentDataContainer container = player.getPersistentDataContainer();
        container.remove(GLOBAL_KEY);
    }

    @Override
    public void removeOverride(UUID uniqueId) {
        Objects.requireNonNull(uniqueId, "uniqueId");

        Player player = Bukkit.getPlayer(uniqueId);
        if (player == null) {
            throw new IllegalStateException("Cannot remove plugin override locale for offline player " + uniqueId);
        }

        PersistentDataContainer container = player.getPersistentDataContainer();
        container.remove(this.overrideKey);
    }

    @Deprecated
    @Override
    public @NotNull Map<UUID, LocaleId> getAll() {
        throw new UnsupportedOperationException("PDC-backed selection manager does not support bulk enumeration.");
    }

    @Deprecated
    @Override
    public void putAll(@NotNull Map<UUID, LocaleId> localeIds) {
        throw new UnsupportedOperationException("PDC-backed selection manager does not support bulk writes.");
    }

    private static @Nullable LocaleId parseLocaleId(@NotNull String raw) {
        try {
            return LocaleId.of(raw);
        } catch (IllegalArgumentException ignored) {
            return null;
        }
    }

}