package com.bhf.learning.spi.impl;

import com.bhf.learning.spi.IdentifierProvider;

public class TimestampIdProvider implements IdentifierProvider {
    @Override
    public String id() {
        return "ts-" + System.currentTimeMillis();
    }

    @Override
    public String name() {
        return "timestamp";
    }
}
