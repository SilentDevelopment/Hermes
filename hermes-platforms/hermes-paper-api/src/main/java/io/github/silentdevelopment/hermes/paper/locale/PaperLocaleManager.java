package io.github.silentdevelopment.hermes.paper.locale;

import io.github.silentdevelopment.hermes.id.LocaleId;
import io.github.silentdevelopment.hermes.locale.LocaleManager;
import net.kyori.adventure.text.Component;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Nullable;

public interface PaperLocaleManager extends LocaleManager<Component> {

    void setConsoleLocale(LocaleId consoleLocale);

    /**
     * The console locale is set per plugin by the plugin using it.
     *
     * @return The locale to use for console.
     */
    @Nullable LocaleId getConsoleLocale();

}