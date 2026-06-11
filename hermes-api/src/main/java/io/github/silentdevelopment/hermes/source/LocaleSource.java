package io.github.silentdevelopment.hermes.source;

import java.io.IOException;
import java.io.InputStream;

public interface LocaleSource {

    Iterable<String> list() throws IOException;

    InputStream open(String name) throws IOException;

}
