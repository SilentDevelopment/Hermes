package io.github.silentdevelopment.hermes.paper.messenger;

import io.github.silentdevelopment.hermes.id.LocaleId;
import io.github.silentdevelopment.hermes.paper.locale.PaperLocaleLoader;
import io.github.silentdevelopment.hermes.paper.locale.PaperLocaleManager;
import io.github.silentdevelopment.hermes.paper.locale.PaperSelectionManager;
import io.github.silentdevelopment.hermes.paper.service.PaperLocaleContext;
import net.kyori.adventure.audience.Audience;
import net.kyori.adventure.text.Component;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.event.Level;

import java.util.UUID;
import java.util.function.UnaryOperator;

public interface PaperMessenger {

    @NotNull JavaPlugin getPlugin();

    @NotNull PaperLocaleContext getLocaleContext();

    @NotNull PaperLocaleLoader getLocaleLoader();

    @NotNull PaperLocaleManager getLocaleManager();

    @NotNull PaperSelectionManager getSelectionManager();

    void setMessageFunction(@NotNull MessageFunction messageFunction);

    @NotNull MessageFunction getMessageFunction();

    @Nullable LocaleId getGlobalLocaleId(@NotNull UUID uniqueId);

    @Nullable LocaleId getPluginLocaleId(@NotNull UUID uniqueId);

    @Nullable LocaleId getResolvedLocaleId(@NotNull UUID uniqueId);

    @Nullable Component getMessage(@NotNull UUID uniqueId, @NotNull String key);

    void sendMessage(@NotNull UUID receiver, @NotNull String key, @Nullable UnaryOperator<Component> function);

    void sendMessage(@NotNull UUID receiver, @NotNull String key);

    void sendMessage(@NotNull String key, @Nullable UnaryOperator<Component> function, @NotNull UUID... receivers);

    void sendMessage(@NotNull String key, @NotNull UUID... receivers);

    void setConsoleMessageFunction(@NotNull ConsoleMessageFunction consoleMessageFunction);

    @NotNull ConsoleMessageFunction getConsoleMessageFunction();

    @Nullable Component getConsoleMessage(@NotNull String key);

    void sendConsoleMessage(@NotNull Level level, @NotNull String key, @Nullable UnaryOperator<Component> function);

    void sendConsoleMessage(@NotNull java.util.logging.Level level, @NotNull String key, @Nullable UnaryOperator<Component> function);

    void sendConsoleMessage(@NotNull Level level, @NotNull String key);

    void sendConsoleMessage(@NotNull java.util.logging.Level level, @NotNull String key);

    @Nullable Component getMessage(@NotNull Audience receiver, @NotNull String key);

    void sendMessage(@NotNull Audience receiver, @NotNull String key, @Nullable UnaryOperator<Component> function);

    void sendMessage(@NotNull Audience receiver, @NotNull String key);

}