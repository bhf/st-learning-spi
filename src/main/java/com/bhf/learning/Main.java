package com.bhf.learning;

import com.bhf.learning.spi.IdentifierProvider;
import com.bhf.learning.spi.IdentifierProviderFactory;

public class Main {
    public static void main(String[] args) {
        IdentifierProvider provider = IdentifierProviderFactory.loadFromConfig();
        System.out.println("Using provider: " + provider.getClass().getName() + " (name=" + provider.name() + ")");
        System.out.println("id: " + provider.id());
    }
}
