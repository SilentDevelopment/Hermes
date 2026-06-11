package io.github.silentdevelopment.hermes.paper.core;

import io.github.silentdevelopment.hermes.codec.LocaleDecoder;
import io.github.silentdevelopment.hermes.codec.yaml.YamlLocaleDecoder;
import io.github.silentdevelopment.hermes.id.LocaleId;
import io.github.silentdevelopment.hermes.io.ClasspathLocaleSync;
import io.github.silentdevelopment.hermes.io.DirectoryLocaleSource;
import io.github.silentdevelopment.hermes.paper.core.command.HermesCommands;
import io.github.silentdevelopment.hermes.paper.core.locale.DefaultPaperLocaleLoader;
import io.github.silentdevelopment.hermes.paper.core.locale.DefaultPaperLocaleManager;
import io.github.silentdevelopment.hermes.paper.core.locale.DefaultPaperSelectionManager;
import io.github.silentdevelopment.hermes.paper.core.service.DefaultPaperLocaleContextConfiguration;
import io.github.silentdevelopment.hermes.paper.core.service.DefaultPaperLocaleService;
import io.github.silentdevelopment.hermes.paper.locale.PaperLocaleLoader;
import io.github.silentdevelopment.hermes.paper.locale.PaperLocaleManager;
import io.github.silentdevelopment.hermes.paper.locale.PaperSelectionManager;
import io.github.silentdevelopment.hermes.paper.messenger.PaperMessenger;
import io.github.silentdevelopment.hermes.paper.service.PaperLocaleContextConfiguration;
import io.github.silentdevelopment.hermes.paper.service.PaperLocaleService;
import io.github.silentdevelopment.hermes.source.LocaleSource;
import org.bukkit.NamespacedKey;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.yaml.snakeyaml.Yaml;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Objects;

public final class Hermes {

    private Hermes() {}

    public static @NotNull Builder init(@NotNull JavaPlugin plugin) {
        return new Builder(plugin);
    }

    public static void registerCommands(@NotNull JavaPlugin plugin, @NotNull PaperMessenger messenger) {
        HermesCommands.registerDefaults(plugin, messenger);
    }

    public static final class Builder {

        private final JavaPlugin plugin;
        private String key = "default";
        private LocaleId defaultLocale;
        private LocaleId consoleLocale;
        private Path localesDirectory;
        private String resourceDefaultsPath;
        private LocaleSource source;
        private LocaleDecoder decoder;
        private PaperLocaleLoader localeLoader;
        private PaperLocaleManager localeManager;
        private PaperSelectionManager selectionManager;
        private boolean recursive;
        private String[] extensions;

        private Builder(@NotNull JavaPlugin plugin) {
            this.plugin = Objects.requireNonNull(plugin, "plugin");
        }

        public @NotNull Builder key(@NotNull String key) {
            String normalized = Objects.requireNonNull(key, "key").trim();
            if (normalized.isEmpty()) {
                throw new IllegalArgumentException("Context key cannot be blank.");
            }

            this.key = normalized;
            return this;
        }

        public @NotNull Builder defaultLocale(@NotNull LocaleId defaultLocale) {
            this.defaultLocale = Objects.requireNonNull(defaultLocale, "defaultLocale");
            return this;
        }

        public @NotNull Builder consoleLocale(@Nullable LocaleId consoleLocale) {
            this.consoleLocale = consoleLocale;
            return this;
        }

        public @NotNull Builder localesDirectory(@NotNull Path localesDirectory) {
            this.localesDirectory = Objects.requireNonNull(localesDirectory, "localesDirectory").toAbsolutePath().normalize();
            return this;
        }

        public @NotNull Builder syncDefaultsFromResources(@NotNull String resourceDefaultsPath) {
            String normalized = Objects.requireNonNull(resourceDefaultsPath, "resourceDefaultsPath").trim();
            if (normalized.isEmpty()) {
                throw new IllegalArgumentException("resourceDefaultsPath cannot be blank.");
            }

            this.resourceDefaultsPath = normalized;
            return this;
        }

        public @NotNull Builder recursive(boolean recursive) {
            this.recursive = recursive;
            return this;
        }

        public @NotNull Builder extensions(@NotNull String... extensions) {
            this.extensions = Objects.requireNonNull(extensions, "extensions");
            return this;
        }

        public @NotNull Builder source(@NotNull LocaleSource source) {
            this.source = Objects.requireNonNull(source, "source");
            return this;
        }

        public @NotNull Builder decoder(@NotNull LocaleDecoder decoder) {
            this.decoder = Objects.requireNonNull(decoder, "decoder");
            return this;
        }

        public @NotNull Builder yaml() {
            this.decoder = new YamlLocaleDecoder(new Yaml());
            this.extensions = new String[]{".yml", ".yaml"};
            return this;
        }

        public @NotNull Builder localeLoader(@NotNull PaperLocaleLoader localeLoader) {
            this.localeLoader = Objects.requireNonNull(localeLoader, "localeLoader");
            return this;
        }

        public @NotNull Builder localeManager(@NotNull PaperLocaleManager localeManager) {
            this.localeManager = Objects.requireNonNull(localeManager, "localeManager");
            return this;
        }

        public @NotNull Builder selectionManager(@NotNull PaperSelectionManager selectionManager) {
            this.selectionManager = Objects.requireNonNull(selectionManager, "selectionManager");
            return this;
        }

        public @NotNull PaperMessenger init() {
            Objects.requireNonNull(this.defaultLocale, "defaultLocale");

            this.ensureResourceDefaults();

            PaperLocaleLoader resolvedLoader = this.resolveLocaleLoader();
            PaperLocaleManager resolvedManager = this.resolveLocaleManager();
            PaperSelectionManager resolvedSelectionManager = this.resolveSelectionManager();

            PaperLocaleContextConfiguration configuration = new DefaultPaperLocaleContextConfiguration(
                    this.key,
                    this.defaultLocale,
                    this.consoleLocale != null ? this.consoleLocale : this.defaultLocale,
                    resolvedLoader,
                    resolvedManager,
                    resolvedSelectionManager
            );

            PaperLocaleService service = new DefaultPaperLocaleService();
            return service.init(this.plugin, configuration);
        }

        private void ensureResourceDefaults() {
            if (this.resourceDefaultsPath == null) {
                return;
            }

            if (this.localesDirectory == null) {
                throw new IllegalStateException("localesDirectory must be set before syncDefaultsFromResources.");
            }

            try {
                new ClasspathLocaleSync(this.plugin.getClass(), this.resourceDefaultsPath, this.localesDirectory).ensureDefaults();
            } catch (IOException ex) {
                throw new RuntimeException("Failed to sync default locale resources.", ex);
            }
        }

        private @NotNull PaperLocaleLoader resolveLocaleLoader() {
            if (this.localeLoader != null) {
                return this.localeLoader;
            }

            LocaleSource resolvedSource = this.resolveSource();
            LocaleDecoder resolvedDecoder = this.resolveDecoder();
            return new DefaultPaperLocaleLoader(resolvedSource, resolvedDecoder);
        }

        private @NotNull PaperLocaleManager resolveLocaleManager() {
            if (this.localeManager != null) {
                return this.localeManager;
            }

            DefaultPaperLocaleManager manager = new DefaultPaperLocaleManager(this.consoleLocale);
            manager.setDefaultLocaleId(this.defaultLocale);
            return manager;
        }

        private @NotNull PaperSelectionManager resolveSelectionManager() {
            if (this.selectionManager != null) {
                return this.selectionManager;
            }

            NamespacedKey overrideKey = new NamespacedKey(this.plugin, this.key + "_locale");
            return new DefaultPaperSelectionManager(overrideKey);
        }

        private @NotNull LocaleSource resolveSource() {
            if (this.source != null) {
                return this.source;
            }

            if (this.localesDirectory == null) {
                throw new IllegalStateException("Either localesDirectory or source must be configured.");
            }

            return new DirectoryLocaleSource(this.localesDirectory, this.recursive, this.extensions);
        }

        private @NotNull LocaleDecoder resolveDecoder() {
            if (this.decoder != null) {
                return this.decoder;
            }

            throw new IllegalStateException("A locale decoder must be configured. Call yaml() or decoder(...).");
        }
    }
}