package io.github.silentdevelopment.hermes.paper.service;

import io.github.silentdevelopment.hermes.service.LocaleContext;
import io.github.silentdevelopment.hermes.paper.locale.PaperLocaleLoader;
import io.github.silentdevelopment.hermes.paper.locale.PaperLocaleManager;
import io.github.silentdevelopment.hermes.paper.locale.PaperSelectionManager;
import net.kyori.adventure.text.Component;
import org.bukkit.NamespacedKey;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

public interface PaperLocaleContext extends LocaleContext<Component, UUID> {

    @Override
    @NotNull PaperLocaleManager getLocaleManager();

    @Override
    @NotNull PaperLocaleLoader getLocaleLoader();

    @Override
    @NotNull PaperSelectionManager getSelectionManager();

    /**
     * Returns the final resolved namespace for this runtime context.
     *
     * @return resolved runtime namespace
     */
    @NotNull NamespacedKey getNamespaceKey();

}