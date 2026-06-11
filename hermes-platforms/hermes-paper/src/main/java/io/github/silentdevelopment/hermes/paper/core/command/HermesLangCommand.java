package io.github.silentdevelopment.hermes.paper.core.command;

import io.github.silentdevelopment.hermes.id.LocaleId;
import io.github.silentdevelopment.hermes.paper.messenger.PaperMessenger;
import io.papermc.paper.command.brigadier.BasicCommand;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;

public final class HermesLangCommand implements BasicCommand {

    private final PaperMessenger messenger;

    public HermesLangCommand(PaperMessenger messenger) {
        this.messenger = Objects.requireNonNull(messenger, "messenger");
    }

    @Override
    public void execute(CommandSourceStack source, String[] args) {
        Objects.requireNonNull(source, "source");
        Objects.requireNonNull(args, "args");

        CommandSender sender = source.getSender();
        if (!(sender instanceof Player player)) {
            sender.sendRichMessage("<red>Only players can use this command.");
            return;
        }

        UUID uniqueId = player.getUniqueId();

        if (args.length == 0) {
            this.sendUsage(sender);
            return;
        }

        String first = args[0].toLowerCase(Locale.ROOT);

        if (first.equalsIgnoreCase("reset")) {
            this.messenger.getSelectionManager().remove(uniqueId);
            sender.sendRichMessage("<red>Global locale reset.");
            return;
        }

        LocaleId localeId = this.parseLocale(sender, args[0]);
        if (localeId == null) {
            sender.sendRichMessage("<red>Invalid locale.");
            return;
        }

        this.messenger.getSelectionManager().put(uniqueId, localeId);
        sender.sendRichMessage("<gray>Global locale set to <gold>" + localeId.value());
    }

    @Override
    public @NotNull Collection<String> suggest(CommandSourceStack source, String[] args) {
        Objects.requireNonNull(source, "source");
        Objects.requireNonNull(args, "args");

        if (args.length == 1) {
            return this.filter(List.of("reset"), args[0], this.availableLocales());
        }

        return List.of();
    }

    @Override
    public String permission() {
        return "hermes.command.locale";
    }

    private void sendUsage(CommandSender sender) {
        sender.sendRichMessage("<gray>/lang <locale>");
        sender.sendRichMessage("<gray>/lang <red>reset");
    }

    private @Nullable LocaleId parseLocale(CommandSender sender, String raw) {
        try {
            return LocaleId.of(raw);
        } catch (IllegalArgumentException ex) {
            sender.sendRichMessage("<red>Invalid locale: <yellow>" + raw);
            return null;
        }
    }

    private Collection<String> availableLocales() {
        return this.messenger.getLocaleManager().getAvailableLocales().keySet().stream()
                .map(LocaleId::value)
                .sorted(Comparator.naturalOrder())
                .toList();
    }

    private Collection<String> filter(Collection<String> fixed, String input, Collection<String> locales) {
        String lowered = input == null ? "" : input.toLowerCase(Locale.ROOT);

        return java.util.stream.Stream.concat(fixed.stream(), locales.stream())
                .filter(value -> value.toLowerCase(Locale.ROOT).startsWith(lowered))
                .distinct()
                .sorted()
                .toList();
    }

    private String format(@Nullable LocaleId localeId) {
        return localeId == null ? "<none>" : localeId.value();
    }

}