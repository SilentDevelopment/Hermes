package io.github.silentdevelopment.hermes.paper.core.messenger;

import io.github.silentdevelopment.hermes.id.LocaleId;
import io.github.silentdevelopment.hermes.locale.LocalePack;
import io.github.silentdevelopment.hermes.paper.locale.PaperLocaleLoader;
import io.github.silentdevelopment.hermes.paper.locale.PaperLocaleManager;
import io.github.silentdevelopment.hermes.paper.locale.PaperSelectionManager;
import io.github.silentdevelopment.hermes.paper.messenger.ConsoleMessageFunction;
import io.github.silentdevelopment.hermes.paper.messenger.MessageFunction;
import io.github.silentdevelopment.hermes.paper.messenger.PaperMessenger;
import io.github.silentdevelopment.hermes.paper.service.PaperLocaleContext;
import net.kyori.adventure.audience.Audience;
import net.kyori.adventure.identity.Identity;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;
import org.bukkit.Bukkit;
import org.bukkit.command.BlockCommandSender;
import org.bukkit.command.ConsoleCommandSender;
import org.bukkit.command.ProxiedCommandSender;
import org.bukkit.command.RemoteConsoleCommandSender;
import org.bukkit.entity.Entity;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.event.Level;

import java.util.Objects;
import java.util.UUID;
import java.util.function.UnaryOperator;

public final class DefaultPaperMessenger implements PaperMessenger {

    private static final Logger LOGGER = LoggerFactory.getLogger(DefaultPaperMessenger.class);

    private final @NotNull JavaPlugin plugin;
    private final @NotNull PaperLocaleContext localeContext;

    private @NotNull ConsoleMessageFunction consoleMessageFunction;
    private @NotNull MessageFunction messageFunction;

    public DefaultPaperMessenger(@NotNull JavaPlugin plugin, @NotNull PaperLocaleContext localeContext) {
        this.plugin = Objects.requireNonNull(plugin, "plugin cannot be null");
        this.localeContext = Objects.requireNonNull(localeContext, "localeContext cannot be null");

        this.messageFunction = (receiver, message) -> {
            final Runnable sendTask = () -> {
                Entity entity = Bukkit.getEntity(receiver);
                if (entity == null) {
                    LOGGER.debug("[ERROR | {}]: Could not find entity receiver {}", this.plugin.getName(), receiver);
                    return;
                }
                entity.sendMessage(message);
            };

            if (Bukkit.isPrimaryThread()) {
                sendTask.run();
            } else {
                Bukkit.getScheduler().getMainThreadExecutor(this.plugin).execute(sendTask);
            }
        };

        this.consoleMessageFunction = (level, message) -> {
            ComponentLogger logger = this.plugin.getComponentLogger();
            switch (level) {
                case INFO -> logger.info(message);
                case WARN -> logger.warn(message);
                case ERROR -> logger.error(message);
                case DEBUG -> logger.debug(message);
                case TRACE -> logger.trace(message);
            }
        };
    }

    @Override
    public @NotNull JavaPlugin getPlugin() {
        return this.plugin;
    }

    @Override
    public @NotNull PaperLocaleContext getLocaleContext() {
        return this.localeContext;
    }

    @Override
    public @NotNull PaperLocaleLoader getLocaleLoader() {
        return this.localeContext.getLocaleLoader();
    }

    @Override
    public @NotNull PaperLocaleManager getLocaleManager() {
        return this.localeContext.getLocaleManager();
    }

    @Override
    public @NotNull PaperSelectionManager getSelectionManager() {
        return this.localeContext.getSelectionManager();
    }

    @Override
    public @Nullable Component getMessage(@NotNull UUID uniqueId, @NotNull String key) {
        Objects.requireNonNull(uniqueId, "uniqueId cannot be null");
        Objects.requireNonNull(key, "key cannot be null");

        LocalePack<Component> locale = this.resolveLocale(uniqueId);
        if (locale == null) {
            return null;
        }

        Component message = locale.getEntry(key);
        if (message != null) {
            return message;
        }

        LocaleId defaultLocaleId = this.localeContext.getLocaleManager().getDefaultLocaleId();
        if (defaultLocaleId == null || defaultLocaleId.equals(locale.getId())) {
            return null;
        }

        LocalePack<Component> defaultLocale = this.localeContext.getLocaleManager().getLocale(defaultLocaleId);
        if (defaultLocale == null) {
            return null;
        }

        return defaultLocale.getEntry(key);
    }

    @Override
    public void setMessageFunction(@NotNull MessageFunction messageFunction) {
        this.messageFunction = Objects.requireNonNull(messageFunction, "messageFunction cannot be null");
    }

    @Override
    public @NotNull MessageFunction getMessageFunction() {
        return this.messageFunction;
    }

    @Override
    public void sendMessage(@NotNull UUID receiver, @NotNull String key, @Nullable UnaryOperator<Component> function) {
        Objects.requireNonNull(receiver, "receiver cannot be null");
        Objects.requireNonNull(key, "key cannot be null");

        Component message = this.getMessage(receiver, key);
        if (message == null) {
            return;
        }

        if (function != null) {
            message = function.apply(message);
        }

        this.messageFunction.send(receiver, message);
    }

    @Override
    public void sendMessage(@NotNull UUID receiver, @NotNull String key) {
        this.sendMessage(receiver, key, null);
    }

    @Override
    public void sendMessage(@NotNull String key, @Nullable UnaryOperator<Component> function, @NotNull UUID... receivers) {
        Objects.requireNonNull(key, "key cannot be null");
        requireNoNullElements(receivers, "receivers");

        for (UUID receiver : receivers) {
            this.sendMessage(receiver, key, function);
        }
    }

    @Override
    public void sendMessage(@NotNull String key, @NotNull UUID... receivers) {
        this.sendMessage(key, null, receivers);
    }

    @Override
    public void setConsoleMessageFunction(@NotNull ConsoleMessageFunction consoleMessageFunction) {
        this.consoleMessageFunction = Objects.requireNonNull(consoleMessageFunction, "consoleMessageFunction cannot be null");
    }

    @Override
    public @NotNull ConsoleMessageFunction getConsoleMessageFunction() {
        return this.consoleMessageFunction;
    }

    @Override
    public @Nullable Component getConsoleMessage(@NotNull String key) {
        Objects.requireNonNull(key, "key cannot be null");

        LocaleId defaultLocaleId = this.localeContext.getLocaleManager().getDefaultLocaleId();
        if (defaultLocaleId == null) {
            return null;
        }

        LocaleId consoleLocaleId = this.localeContext.getLocaleManager().getConsoleLocale();
        if (consoleLocaleId == null) {
            consoleLocaleId = defaultLocaleId;
        }

        LocalePack<Component> consoleLocale = this.localeContext.getLocaleManager().getLocale(consoleLocaleId);
        if (consoleLocale == null) {
            consoleLocale = this.localeContext.getLocaleManager().getLocale(defaultLocaleId);
        }

        if (consoleLocale == null) {
            return null;
        }

        Component message = consoleLocale.getEntry(key);
        if (message != null) {
            return message;
        }

        if (defaultLocaleId.equals(consoleLocale.getId())) {
            return null;
        }

        LocalePack<Component> defaultLocale = this.localeContext.getLocaleManager().getLocale(defaultLocaleId);
        if (defaultLocale == null) {
            return null;
        }

        return defaultLocale.getEntry(key);
    }

    @Override
    public void sendConsoleMessage(@NotNull Level level, @NotNull String key, @Nullable UnaryOperator<Component> function) {
        Objects.requireNonNull(level, "level cannot be null");
        Objects.requireNonNull(key, "key cannot be null");

        Component message = this.getConsoleMessage(key);
        if (message == null) {
            return;
        }

        if (function != null) {
            message = function.apply(message);
        }

        this.consoleMessageFunction.send(level, message);
    }

    @Override
    public void sendConsoleMessage(@NotNull java.util.logging.Level level, @NotNull String key, @Nullable UnaryOperator<Component> function) {
        this.sendConsoleMessage(toSLF4JLevel(level), key, function);
    }

    @Override
    public void sendConsoleMessage(@NotNull Level level, @NotNull String key) {
        this.sendConsoleMessage(level, key, null);
    }

    @Override
    public void sendConsoleMessage(@NotNull java.util.logging.Level level, @NotNull String key) {
        this.sendConsoleMessage(toSLF4JLevel(level), key);
    }

    @Override
    public @Nullable LocaleId getGlobalLocaleId(@NotNull UUID uniqueId) {
        Objects.requireNonNull(uniqueId, "uniqueId cannot be null");
        return this.getSelectionManager().get(uniqueId);
    }

    @Override
    public @Nullable LocaleId getPluginLocaleId(@NotNull UUID uniqueId) {
        Objects.requireNonNull(uniqueId, "uniqueId cannot be null");
        return this.getSelectionManager().getOverride(uniqueId);
    }

    @Override
    public @Nullable LocaleId getResolvedLocaleId(@NotNull UUID uniqueId) {
        Objects.requireNonNull(uniqueId, "uniqueId cannot be null");

        LocaleId pluginLocaleId = this.getPluginLocaleId(uniqueId);
        if (pluginLocaleId != null && this.getLocaleManager().getLocale(pluginLocaleId) != null) {
            return pluginLocaleId;
        }

        LocaleId globalLocaleId = this.getGlobalLocaleId(uniqueId);
        if (globalLocaleId != null && this.getLocaleManager().getLocale(globalLocaleId) != null) {
            return globalLocaleId;
        }

        LocaleId defaultLocaleId = this.getLocaleManager().getDefaultLocaleId();
        if (defaultLocaleId != null && this.getLocaleManager().getLocale(defaultLocaleId) != null) {
            return defaultLocaleId;
        }

        return null;
    }

    @Override
    public @Nullable Component getMessage(@NotNull Audience receiver, @NotNull String key) {
        Objects.requireNonNull(receiver, "receiver cannot be null");
        Objects.requireNonNull(key, "key cannot be null");

        if (isConsole(receiver)) {
            return this.getConsoleMessage(key);
        }

        UUID uniqueId = receiver.getOrDefault(Identity.UUID, null);
        if (uniqueId == null) {
            return null;
        }

        return this.getMessage(uniqueId, key);
    }

    @Override
    public void sendMessage(@NotNull Audience receiver, @NotNull String key, @Nullable UnaryOperator<Component> function) {
        Objects.requireNonNull(receiver, "receiver cannot be null");
        Objects.requireNonNull(key, "key cannot be null");

        if (isConsole(receiver)) {
            this.sendConsoleMessage(Level.INFO, key, function);
            return;
        }

        UUID uniqueId = receiver.getOrDefault(Identity.UUID, null);
        if (uniqueId == null) {
            return;
        }

        this.sendMessage(uniqueId, key, function);
    }

    @Override
    public void sendMessage(@NotNull Audience receiver, @NotNull String key) {
        this.sendMessage(receiver, key, null);
    }

    private @Nullable LocalePack<Component> resolveLocale(@NotNull UUID uniqueId) {
        Objects.requireNonNull(uniqueId, "uniqueId cannot be null");

        LocaleId overrideLocaleId = this.getSelectionManager().getOverride(uniqueId);
        if (overrideLocaleId != null) {
            LocalePack<Component> overrideLocale = this.getLocaleManager().getLocale(overrideLocaleId);
            if (overrideLocale != null) {
                return overrideLocale;
            }
        }

        LocaleId globalLocaleId = this.getSelectionManager().get(uniqueId);
        if (globalLocaleId != null) {
            LocalePack<Component> globalLocale = this.getLocaleManager().getLocale(globalLocaleId);
            if (globalLocale != null) {
                return globalLocale;
            }
        }

        LocaleId defaultLocaleId = this.getLocaleManager().getDefaultLocaleId();
        if (defaultLocaleId == null) {
            return null;
        }

        return this.getLocaleManager().getLocale(defaultLocaleId);
    }

    @SuppressWarnings("UnusedReturnValue")
    private static <T> @NotNull T[] requireNoNullElements(@NotNull T[] array, @NotNull String name) {
        Objects.requireNonNull(array, name + " cannot be null");
        for (int i = 0; i < array.length; i++) {
            Objects.requireNonNull(array[i], name + "[" + i + "] cannot be null");
        }
        return array;
    }

    private static boolean isConsole(@NotNull Audience receiver) {
        return receiver instanceof ConsoleCommandSender
                || receiver instanceof RemoteConsoleCommandSender
                || receiver instanceof BlockCommandSender
                || receiver instanceof ProxiedCommandSender;
    }

    private static @NotNull Level toSLF4JLevel(@Nullable java.util.logging.Level level) {
        if (level == null) {
            return Level.INFO;
        }
        if (level == java.util.logging.Level.SEVERE) {
            return Level.ERROR;
        }
        if (level == java.util.logging.Level.WARNING) {
            return Level.WARN;
        }
        if (level == java.util.logging.Level.FINE) {
            return Level.DEBUG;
        }
        if (level == java.util.logging.Level.FINER || level == java.util.logging.Level.FINEST) {
            return Level.TRACE;
        }
        return Level.INFO;
    }

}