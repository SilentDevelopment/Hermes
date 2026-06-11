package io.github.silentdevelopment.hermes.paper.service;

import io.github.silentdevelopment.hermes.paper.messenger.PaperMessenger;
import org.bukkit.NamespacedKey;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Collection;

public interface PaperLocaleService {

    PaperMessenger init(JavaPlugin plugin, PaperLocaleContextConfiguration configuration);

    @NotNull PaperLocaleContext createContext(@NotNull JavaPlugin plugin, @NotNull PaperLocaleContextConfiguration configuration);

    @Nullable PaperLocaleContext getContext(@NotNull NamespacedKey namespace);

    @Nullable PaperLocaleContext getContext(@NotNull JavaPlugin plugin, @NotNull String key);

    boolean hasContext(@NotNull NamespacedKey namespace);

    boolean hasContext(@NotNull JavaPlugin plugin, @NotNull String key);

    void removeContext(@NotNull NamespacedKey namespace);

    void removeContext(@NotNull JavaPlugin plugin, @NotNull String key);

    @NotNull Collection<PaperLocaleContext> getPaperContexts();

}
