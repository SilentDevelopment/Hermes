package io.github.silentdevelopment.hermes.paper.service;

import io.github.silentdevelopment.hermes.id.LocaleId;
import io.github.silentdevelopment.hermes.paper.locale.PaperLocaleLoader;
import io.github.silentdevelopment.hermes.paper.locale.PaperLocaleManager;
import io.github.silentdevelopment.hermes.paper.locale.PaperSelectionManager;
import org.bukkit.NamespacedKey;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface PaperLocaleContextConfiguration {

    @NotNull String getKey();

    @NotNull LocaleId getDefaultLocale();

    @Nullable LocaleId getConsoleLocale();

    @NotNull PaperLocaleLoader getLocaleLoader();

    @NotNull PaperLocaleManager getLocaleManager();

    @NotNull PaperSelectionManager getSelectionManager();

    @NotNull NamespacedKey resolveNamespace(@NotNull JavaPlugin plugin);

}