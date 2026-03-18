<a id="top"></a>
[![StayTuned](https://img.shields.io/badge/~%24-StayTuned_-000000?style=flat&labelColor=000000&color=000000)](https://sanjeev.pages.dev)

# st-learning-spi

Service Provider Interface (SPI) learning example in Java. This example uses SPI to load different ID providers.

## SPI Example: IdentifierProvider

Added a simple Service Provider Interface (SPI) example that provides identifier strings.

- Interface: `com.bhf.learning.spi.IdentifierProvider`
- Providers:
	- `com.bhf.learning.spi.impl.RandomUuidProvider` — returns a random UUID string
	- `com.bhf.learning.spi.impl.TimestampIdProvider` — returns a timestamp-based id

The service descriptor is located at `src/main/resources/META-INF/services/com.bhf.learning.spi.IdentifierProvider`.

Run the tests to see ServiceLoader discover the implementations:

```bash
./gradlew test
```

You can also load providers at runtime using `ServiceLoader.load(com.bhf.learning.spi.IdentifierProvider.class)`.

## Configuration-based selection

The project includes `com.bhf.learning.spi.IdentifierProviderFactory` which selects a provider by configuration. Providers expose a stable `name()` value (recommended) — current providers provide these names:

- `uuid` — `RandomUuidProvider`
- `timestamp` — `TimestampIdProvider`

Selection order used by the factory:
1) System property `identifier.provider` (e.g. `-Didentifier.provider=timestamp`)
2) Environment variable `IDENTIFIER_PROVIDER`
3) First provider discovered by `ServiceLoader` (fallback)

The configured value matches either `name()` (case-insensitive), the simple class name, or the full class name.

Examples:

Run with system property (Gradle):
```bash
./gradlew run --no-daemon --console=plain -Didentifier.provider=timestamp
```

Run with environment variable:
```bash
IDENTIFIER_PROVIDER=uuid ./gradlew run --no-daemon --console=plain
```

Programmatic usage:
```java
IdentifierProvider p = IdentifierProviderFactory.loadFromConfig();
System.out.println(p.name() + " -> " + p.id());
```


## Running Tests

Build, run the sample applications, or run tests with the Gradle wrapper (recommended):

```bash
# Run the test suite
./gradlew test
```
