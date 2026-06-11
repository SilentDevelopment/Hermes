package io.github.silentdevelopment.hermes.codec;

import java.io.IOException;
import java.io.InputStream;

public interface LocaleDecoder {

    DecodedLocale decode(InputStream input, String sourceName) throws IOException;

}