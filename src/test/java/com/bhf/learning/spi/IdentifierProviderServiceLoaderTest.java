package com.bhf.learning.spi;

import org.junit.jupiter.api.Test;

import java.util.ServiceLoader;

import static org.junit.jupiter.api.Assertions.*;

public class IdentifierProviderServiceLoaderTest {

    @Test
    void serviceLoaderFindsProviders() {
        ServiceLoader<IdentifierProvider> loader = ServiceLoader.load(IdentifierProvider.class);
        int count = 0;
        for (IdentifierProvider p : loader) {
            assertNotNull(p.id());
            assertFalse(p.id().trim().isEmpty());
            count++;
        }
        assertTrue(count >= 1, "At least one IdentifierProvider should be available via ServiceLoader");
    }
}
