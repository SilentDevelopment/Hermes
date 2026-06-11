package io.github.silentdevelopment.hermes.service;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Collection;

public interface LocaleService {

    @NotNull <T, R> LocaleContext<T, R> createContext(@NotNull LocaleContextConfiguration<T, R> configuration);

    boolean hasContext(@NotNull String namespace);

    @Nullable LocaleContext<?, ?> getContext(@NotNull String namespace);

    @NotNull Collection<LocaleContext<?, ?>> getContexts();

    void removeContext(@NotNull String namespace);

}