<h1 align="center">JSenML Facade</h1>

<p align="center">
  <a href="https://github.com/jsenml/jsenml-facade/actions/workflows/ci.yml"><img src="https://github.com/jsenml/jsenml-facade/actions/workflows/ci.yml/badge.svg" alt="Build Status"></a>
  <a href="https://central.sonatype.com/artifact/io.github.jsenml/jsenml-json"><img src="https://img.shields.io/maven-central/v/io.github.jsenml/jsenml-json" alt="Sonatype"></a>
  <a href="https://github.com/jsenml/jsenml-facade/blob/main/LICENSE"><img src="https://img.shields.io/badge/license-Apache%202.0-green" alt="License"></a>
</p>

SenML ([RFC 8428](https://www.rfc-editor.org/rfc/rfc8428)) representations of the
[`jsenml-api`](https://github.com/jsenml/jsenml-api) model: JSON (`jsenml-json`) and CBOR (`jsenml-cbor`). Each module
provides a codec interface, an entry point and a provider SPI for backends, and has no serialization library
dependencies.

Full documentation - codecs, backends, representations and writing a backend - lives in [`docs/`](docs) and is published
to the [wiki](https://github.com/jsenml/jsenml-facade/wiki).

## `jsenml-json`

SenML JSON (`application/senml+json`, [RFC 8428, Section 5](https://www.rfc-editor.org/rfc/rfc8428#section-5)).

- `SenmlJson` - entry point with `toJson`, `toJsonBytes` and `fromJson`; `jsonCodec()` returns the default codec.
- `SenmlJsonCodec` - encodes a pack to a `String`, a `Writer` or UTF-8 bytes and decodes it from a `String`, a `Reader`
  or bytes. Implementations are thread-safe, produce identical output and report failures with `SenmlCodecException`.
- `SenmlJsonCodecProvider` - SPI of backends: a unique name, a priority and a factory of codecs.

## `jsenml-cbor`

SenML CBOR (`application/senml+cbor`, [RFC 8428, Section 6](https://www.rfc-editor.org/rfc/rfc8428#section-6)).

- `SenmlCbor` - entry point with `toCbor` and `fromCbor`; `cborCodec()` returns the default codec.
- `SenmlCborCodec` - encodes a pack to bytes or an `OutputStream` and decodes it from bytes or an `InputStream`, with
  the same guarantees as `SenmlJsonCodec`. `SenmlCborFormat` holds the integer labels.
- `SenmlCborCodecProvider` - SPI of backends, like the JSON one.

## Installation

Add the module of the representation and a backend that implements it. Gradle:

```kotlin
dependencies {
    implementation("io.github.jsenml:jsenml-json:<version>")
    // and a backend of the representation
}
```

Maven:

```xml
<dependency>
  <groupId>io.github.jsenml</groupId>
  <artifactId>jsenml-json</artifactId>
  <version>${jsenml.version}</version>
</dependency>
```

The `jsenml-cbor` module is added the same way. The modules bring [`jsenml-api`](https://github.com/jsenml/jsenml-api)
and work on Java 8+; on Java 9+ they are the JPMS modules `io.github.jsenml.json` and `io.github.jsenml.cbor`.

## Encode and decode

```java
String json = SenmlJson.toJson(pack);
SenmlPack decoded = SenmlJson.fromJson(json);
```

CBOR works the same way with `SenmlCbor`.

## Building

```shell
./gradlew  # spotlessApply build
```

See [Development](https://github.com/jsenml/jsenml-facade/blob/main/docs/Development.md) for conventions, CI and releasing.

Licensed under the [Apache License 2.0](LICENSE).
