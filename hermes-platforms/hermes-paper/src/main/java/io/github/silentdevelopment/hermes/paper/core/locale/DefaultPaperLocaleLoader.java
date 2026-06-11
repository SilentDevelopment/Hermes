package io.github.silentdevelopment.hermes.paper.core.locale;

import io.github.silentdevelopment.hermes.codec.LocaleDecoder;
import io.github.silentdevelopment.hermes.core.DefaultLocaleLoader;
import io.github.silentdevelopment.hermes.core.DefaultLocalePack;
import io.github.silentdevelopment.hermes.paper.locale.PaperLocaleLoader;
import io.github.silentdevelopment.hermes.source.LocaleSource;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;

import java.util.Objects;

public final class DefaultPaperLocaleLoader extends DefaultLocaleLoader<Component> implements PaperLocaleLoader {

    public DefaultPaperLocaleLoader(LocaleSource source, LocaleDecoder decoder) {
        super(
                Objects.requireNonNull(source, "source"),
                Objects.requireNonNull(decoder, "decoder"),
                DefaultPaperLocaleLoader::mapValue,
                DefaultLocalePack::new
        );
    }

    private static Component mapValue(Object raw) {
        if (raw == null) {
            return null;
        }

        return MiniMessage.miniMessage().deserialize(String.valueOf(raw));
    }
}