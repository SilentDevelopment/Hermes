package io.github.silentdevelopment.hermes.paper.core.command;

import io.github.silentdevelopment.hermes.paper.messenger.PaperMessenger;
import io.papermc.paper.command.brigadier.BasicCommand;
import io.papermc.paper.plugin.lifecycle.event.types.LifecycleEvents;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.plugin.java.JavaPlugin;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Objects;

public final class HermesCommands {

    private static final Logger LOGGER = LoggerFactory.getLogger(HermesCommands.class);

    private HermesCommands() {}

    public static void registerDefaults(JavaPlugin plugin, PaperMessenger messenger) {
        Objects.requireNonNull(plugin, "plugin");
        Objects.requireNonNull(messenger, "messenger");

        Command lang = Bukkit.getCommandMap().getCommand("lang");
        if (lang != null) {
            LOGGER.debug("Hermes command '{}' is already registered. Skipping registration.", "lang");
            return;
        }

        BasicCommand command = new HermesLangCommand(messenger);

        plugin.getLifecycleManager().registerEventHandler(LifecycleEvents.COMMANDS, event -> {
            event.registrar().register("lang", "Manage locale preferences", List.of("language"), command);
        });
    }

}