package io.github.silentdevelopment.hermes.service;

import io.github.silentdevelopment.hermes.id.LocaleId;
import io.github.silentdevelopment.hermes.locale.LocaleLoader;
import io.github.silentdevelopment.hermes.locale.LocaleManager;
import io.github.silentdevelopment.hermes.locale.LocaleSelectionManager;
import org.jetbrains.annotations.NotNull;

public interface LocaleContextConfiguration<T, R> {

    @NotNull String getNamespace();

    @NotNull LocaleId getDefaultLocale();

    @NotNull LocaleLoader<T> getLocaleLoader();

    @NotNull LocaleManager<T> getLocaleManager();

    @NotNull LocaleSelectionManager<R> getSelectionManager();

}
