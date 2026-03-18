package com.bhf.learning.spi;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class IdentifierProviderFactoryTest {

    @AfterEach
    void clear() {
        System.clearProperty("identifier.provider");
    }

    @Test
    void selectsProviderByNameSystemProperty() {
        System.setProperty("identifier.provider", "timestamp");
        IdentifierProvider p = IdentifierProviderFactory.loadFromConfig();
        assertEquals("timestamp", p.name());
    }

    @Test
    void selectsProviderBySimpleClassName() {
        System.setProperty("identifier.provider", "RandomUuidProvider");
        IdentifierProvider p = IdentifierProviderFactory.loadFromConfig();
        assertEquals("uuid", p.name());
    }
}
