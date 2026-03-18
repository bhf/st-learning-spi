package com.bhf.learning.spi.impl;

import com.bhf.learning.spi.IdentifierProvider;
import java.util.UUID;

public class RandomUuidProvider implements IdentifierProvider {
    @Override
    public String id() {
        return UUID.randomUUID().toString();
    }

    @Override
    public String name() {
        return "uuid";
    }
}
