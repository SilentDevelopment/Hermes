package io.github.silentdevelopment.hermes.io;

import io.github.silentdevelopment.hermes.source.LocaleSource;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Stream;

public final class DirectoryLocaleSource implements LocaleSource {

    private final Path directory;
    private final boolean recursive;
    private final Set<String> extensions;

    public DirectoryLocaleSource(Path directory, String... extensions) {
        this(directory, false, extensions);
    }

    public DirectoryLocaleSource(Path directory, boolean recursive, String... extensions) {
        this.directory = Objects.requireNonNull(directory, "directory").toAbsolutePath().normalize();
        this.recursive = recursive;
        this.extensions = normalizeExtensions(extensions);
    }

    @Override
    public List<String> list() throws IOException {
        if (Files.notExists(this.directory)) {
            return List.of();
        }

        if (!Files.isDirectory(this.directory)) {
            throw new IOException("Locale source path is not a directory: " + this.directory);
        }

        try (Stream<Path> stream = this.recursive ? Files.walk(this.directory) : Files.list(this.directory)) {
            return stream
                    .filter(Files::isRegularFile)
                    .filter(this::hasAllowedExtension)
                    .map(this.directory::relativize)
                    .map(Path::toString)
                    .map(name -> name.replace('\\', '/'))
                    .sorted()
                    .toList();
        }
    }

    @Override
    public InputStream open(String name) throws IOException {
        Objects.requireNonNull(name, "name");

        if (name.isBlank()) {
            throw new IllegalArgumentException("Locale source entry name cannot be blank");
        }

        Path resolved = this.directory.resolve(name).normalize();

        if (!resolved.startsWith(this.directory)) {
            throw new IllegalArgumentException("Refusing to open path outside locale directory: " + name);
        }

        if (!hasAllowedExtension(resolved)) {
            throw new IllegalArgumentException("Locale source entry has disallowed extension: " + name);
        }

        if (Files.notExists(resolved)) {
            throw new NoSuchFileException("Locale source entry not found: " + resolved);
        }

        if (!Files.isRegularFile(resolved)) {
            throw new IOException("Locale source entry is not a regular file: " + resolved);
        }

        return Files.newInputStream(resolved);
    }

    public Path getDirectory() {
        return this.directory;
    }

    public boolean isRecursive() {
        return this.recursive;
    }

    public Set<String> getExtensions() {
        return Collections.unmodifiableSet(this.extensions);
    }

    private boolean hasAllowedExtension(Path path) {
        if (this.extensions.isEmpty()) {
            return true;
        }

        String fileName = path.getFileName().toString().toLowerCase(Locale.ROOT);
        for (String extension : this.extensions) {
            if (fileName.endsWith(extension)) {
                return true;
            }
        }

        return false;
    }

    private static Set<String> normalizeExtensions(String... extensions) {
        if (extensions == null || extensions.length == 0) {
            return Set.of();
        }

        Set<String> normalized = new LinkedHashSet<>();
        for (String extension : extensions) {
            if (extension == null) {
                continue;
            }

            String value = extension.trim().toLowerCase(Locale.ROOT);
            if (value.isEmpty()) {
                continue;
            }

            if (!value.startsWith(".")) {
                value = "." + value;
            }

            normalized.add(value);
        }

        return Set.copyOf(normalized);
    }
}