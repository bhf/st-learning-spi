package com.bhf.learning.spi;

public interface IdentifierProvider {
    /**
     * Returns an identifier string (e.g. UUID)
     */
    String id();

    /**
     * A short, stable provider name used for configuration-based selection.
     * Example values: "uuid", "timestamp".
     */
    String name();
}
