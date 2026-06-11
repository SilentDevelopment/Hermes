package io.github.silentdevelopment.hermes.id;

import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/**
 * Locale identifier with a string form.
 * <p>
 * Examples:
 *  - en
 *  - en-US
 *  - zh-Hant-TW
 * <p>
 * Format:
 *  - trims
 *  - converts '_' to '-'
 *  - lowercases language subtag
 *  - uppercases 2-letter region subtag
 *  - title-cases 4-letter script subtag
 *  - leaves other subtags as provided
 */
public final class LocaleId {

    // canonical form: en, en-US, zh-Hant-TW
    private final String value;

    // Intern/cache canonical ids to avoid duplicate LocaleId instances across loads/lookups.
    private static final ConcurrentMap<String, LocaleId> CACHE = new ConcurrentHashMap<>(256);

    private LocaleId(String canonicalValue) {
        this.value = canonicalValue;
    }

    /**
     * Creates or returns the id.
     *
     * @param input The ID of the locale.
     * @param normalize Whether the ID should be "normalized".
     */
    public static LocaleId of(String input, boolean normalize) {
        Objects.requireNonNull(input, "locale id cannot be null");
        String canonical = input;
        if (normalize) {
            canonical = normalize(input);
        }
        if (canonical.isEmpty()) {
            throw new IllegalArgumentException("locale id cannot be empty");
        }
        return CACHE.computeIfAbsent(canonical, LocaleId::new);
    }

    public static LocaleId of(String input) {
        return of(input, true);
    }

    /**
     * Returns the canonical string value.
     */
    public String value() {
        return value;
    }

    /**
     *  en-US -> en
     *  zh-Hant-TW -> zh-Hant
     *  en -> null
     */
    public LocaleId parent() {
        int idx = value.lastIndexOf('-');
        if (idx <= 0) return null;
        String parent = value.substring(0, idx);
        return CACHE.computeIfAbsent(parent, LocaleId::new);
    }

    @Override
    public String toString() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof LocaleId other)) return false;
        return value.equals(other.value);
    }

    @Override
    public int hashCode() {
        return value.hashCode();
    }

    /**
     * Normalizes a locale tag string using a practical, lenient policy.
     *
     * <p>Not full BCP-47 validation; primarily standardizes common casing and separators.
     *
     * @param raw user-provided locale tag string
     * @return normalized locale tag, or an empty string if the trimmed input is empty
     * @throws IllegalArgumentException if the tag contains empty segments (e.g. {@code en--US})
     */
    private static String normalize(String raw) {
        String s = raw.trim();
        if (s.isEmpty()) return "";

        final int n = s.length();
        StringBuilder out = new StringBuilder(n + 4);

        int partIndex = 0;
        int segStart = 0;

        boolean sawScript = false;
        boolean sawRegion = false;
        boolean coreClosed = false;

        for (int i = 0; i <= n; i++) {
            char c = (i == n) ? '\0' : s.charAt(i);
            boolean sep = (i == n) || c == '-' || c == '_';

            if (!sep) continue;

            if (i == segStart) {
                throw new IllegalArgumentException("invalid locale id: " + raw);
            }

            String seg = s.substring(segStart, i);

            String norm;
            if (partIndex == 0) {
                // language
                norm = seg.toLowerCase(Locale.ROOT);
            } else if (!coreClosed) {
                if (!sawScript && partIndex == 1 && seg.length() == 4 && isAlpha(seg)) {
                    // script
                    norm = titleCaseAscii(seg);
                    sawScript = true;
                } else if (!sawRegion
                        && ((partIndex == 1 && !sawScript) || (partIndex == 2 && sawScript))
                        && isRegion(seg)) {
                    // region
                    norm = seg.length() == 2 ? seg.toUpperCase(Locale.ROOT) : seg;
                    sawRegion = true;
                } else {
                    // leave variant/extensions/custom subtags as provided
                    norm = seg;
                    coreClosed = true;
                }
            } else {
                // leave variant/extensions/custom subtags as provided
                norm = seg;
            }

            if (partIndex > 0) out.append('-');
            out.append(norm);

            partIndex++;
            segStart = i + 1;
        }

        return out.toString();
    }

    private static boolean isRegion(String s) {
        return (s.length() == 2 && isAlpha(s)) || (s.length() == 3 && isNumeric(s));
    }

    private static boolean isNumeric(String s) {
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c < '0' || c > '9') return false;
        }
        return true;
    }

    /**
     * Returns whether the provided string contains only ASCII alphabetic characters.
     */
    private static boolean isAlpha(String s) {
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (!((c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z'))) return false;
        }
        return true;
    }

    /**
     * Converts a 4-letter ASCII script subtag to title case.
     * Example: "hant" -> "Hant".
     */
    private static String titleCaseAscii(String s) {
        String lower = s.toLowerCase(Locale.ROOT);
        return Character.toUpperCase(lower.charAt(0)) + lower.substring(1);
    }

}