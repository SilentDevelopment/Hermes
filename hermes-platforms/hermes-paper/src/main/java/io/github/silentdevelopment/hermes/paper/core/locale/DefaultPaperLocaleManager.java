package io.github.silentdevelopment.hermes.paper.core.locale;

import io.github.silentdevelopment.hermes.id.LocaleId;
import io.github.silentdevelopment.hermes.core.manager.DefaultLocaleManager;
import io.github.silentdevelopment.hermes.paper.locale.PaperLocaleManager;
import net.kyori.adventure.text.Component;
import org.jetbrains.annotations.Nullable;

public class DefaultPaperLocaleManager extends DefaultLocaleManager<Component> implements PaperLocaleManager {

    private LocaleId consoleLocale;

    public DefaultPaperLocaleManager(@Nullable LocaleId consoleLocale) {
        this.consoleLocale = consoleLocale;
    }

    public void setConsoleLocale(LocaleId consoleLocale) {
        this.consoleLocale = consoleLocale;
    }

    public @Nullable LocaleId getConsoleLocale() {
        return consoleLocale;
    }

}
