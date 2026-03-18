package com.bhf.learning.spi;

import java.util.ServiceLoader;
import java.util.Optional;

public final class IdentifierProviderFactory {
    private IdentifierProviderFactory() {}

    /**
     * Load provider based on configuration order:
     * 1) System property `identifier.provider`
     * 2) Env var `IDENTIFIER_PROVIDER`
     * 3) First provider discovered by ServiceLoader
     *
     * The configured value matches either `name()` (recommended) or full/simple class name.
     */
    public static IdentifierProvider loadFromConfig() {
        String cfg = System.getProperty("identifier.provider");
        if (cfg == null || cfg.isBlank()) {
            cfg = System.getenv("IDENTIFIER_PROVIDER");
        }

        ServiceLoader<IdentifierProvider> loader = ServiceLoader.load(IdentifierProvider.class);

        if (cfg == null || cfg.isBlank()) {
            return loader.findFirst()
                    .orElseThrow(() -> new IllegalStateException("No IdentifierProvider available"));
        }

        String wanted = cfg.trim();

        Optional<IdentifierProvider> match = loader.stream()
                .map(ServiceLoader.Provider::get)
                .filter(p -> {
                    String cls = p.getClass().getName();
                    String simple = p.getClass().getSimpleName();
                    String pname = p.name();
                    return cls.equals(wanted) || simple.equals(wanted) || pname.equalsIgnoreCase(wanted);
                })
                .findFirst();

        return match.orElseThrow(() -> new IllegalArgumentException("No IdentifierProvider matching: " + wanted));
    }
}
