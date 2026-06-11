package io.github.silentdevelopment.hermes.io;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.FileSystem;
import java.nio.file.FileSystemAlreadyExistsException;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Stream;

public final class ClasspathLocaleSync {

    private final ClassLoader classLoader;
    private final String resourceDir;
    private final Path targetDir;

    public ClasspathLocaleSync(Class<?> anchor, String resourceDir, Path targetDir) {
        this(Objects.requireNonNull(anchor, "anchor").getClassLoader(), resourceDir, targetDir);
    }

    public ClasspathLocaleSync(ClassLoader classLoader, String resourceDir, Path targetDir) {
        this.classLoader = Objects.requireNonNull(classLoader, "classLoader");
        this.resourceDir = normalize(resourceDir);
        this.targetDir = Objects.requireNonNull(targetDir, "targetDir");
    }

    public void ensureDefaults() throws IOException {
        Files.createDirectories(this.targetDir);

        URL url = this.classLoader.getResource(this.resourceDir);
        if (url == null) {
            throw new IOException("Classpath resource directory not found: " + this.resourceDir);
        }

        try {
            URI uri = url.toURI();
            if ("jar".equalsIgnoreCase(uri.getScheme())) {
                syncFromJarUri(uri);
                return;
            }

            syncFromFileUri(uri);
        } catch (URISyntaxException ex) {
            throw new IOException("Invalid classpath URI for: " + this.resourceDir, ex);
        }
    }

    private void syncFromFileUri(URI uri) throws IOException {
        syncFromRoot(Path.of(uri));
    }

    private void syncFromJarUri(URI jarResourceUri) throws IOException {
        String value = jarResourceUri.toString();
        int bang = value.indexOf("!/");
        if (bang < 0) {
            throw new IOException("Unexpected JAR resource URI: " + jarResourceUri);
        }

        URI jarFsUri = URI.create(value.substring(0, bang));
        String internal = value.substring(bang + 1);

        JarFsRef ref = openJarFs(jarFsUri);
        try {
            syncFromRoot(ref.fileSystem.getPath(internal));
        } finally {
            if (ref.closeOnFinish) {
                ref.fileSystem.close();
            }
        }
    }

    private void syncFromRoot(Path root) throws IOException {
        try (Stream<Path> stream = Files.walk(root)) {
            for (Path path : (Iterable<Path>) stream::iterator) {
                Path relative = root.relativize(path);
                if (relative.toString().isEmpty()) {
                    continue;
                }

                Path output = this.targetDir.resolve(relative.toString());
                if (Files.isDirectory(path)) {
                    if (Files.notExists(output)) {
                        Files.createDirectories(output);
                    }
                    continue;
                }

                if (!Files.isRegularFile(path)) {
                    continue;
                }

                Path parent = output.getParent();
                if (parent != null) {
                    Files.createDirectories(parent);
                }

                if (Files.notExists(output)) {
                    Files.copy(path, output);
                }
            }
        }
    }

    private static String normalize(String resourceDir) {
        String value = Objects.requireNonNull(resourceDir, "resourceDir").trim();
        while (value.startsWith("/")) {
            value = value.substring(1);
        }
        while (value.endsWith("/")) {
            value = value.substring(0, value.length() - 1);
        }
        if (value.isEmpty()) {
            throw new IllegalArgumentException("resourceDir cannot be blank");
        }
        return value;
    }

    private static JarFsRef openJarFs(URI jarFsUri) throws IOException {
        try {
            return new JarFsRef(FileSystems.newFileSystem(jarFsUri, Map.of()), true);
        } catch (FileSystemAlreadyExistsException ignored) {
            return new JarFsRef(FileSystems.getFileSystem(jarFsUri), false);
        }
    }

    private record JarFsRef(FileSystem fileSystem, boolean closeOnFinish) {
    }
}