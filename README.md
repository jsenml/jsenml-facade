# JSenML Facade

[![CI](https://github.com/jsenml/jsenml-facade/actions/workflows/ci.yml/badge.svg)](https://github.com/jsenml/jsenml-facade/actions/workflows/ci.yml)

SenML ([RFC 8428](https://www.rfc-editor.org/rfc/rfc8428)) representations of the
[`jsenml-api`](https://github.com/jsenml/jsenml-api) model: JSON (`jsenml-json`) and CBOR (`jsenml-cbor`). Each module
provides a codec interface, an entry point and a provider SPI for backends, and has no serialization library
dependencies.

Full documentation - codecs, backends, representations and writing a backend - lives in [`docs/`](docs) and is published
to the [wiki](https://github.com/jsenml/jsenml-facade/wiki).

## `jsenml-json`

SenML JSON (`application/senml+json`): `SenmlJsonCodec`, its SPI and the `SenmlJson` entry point. Contract tests for
backends are in its tests (`AbstractSenmlJsonCodecTest`).

## `jsenml-cbor`

SenML CBOR (`application/senml+cbor`): `SenmlCborCodec`, its SPI, integer labels (`SenmlCborFormat`) and the
`SenmlCbor` entry point. Contract tests for backends are in its tests (`AbstractSenmlCborCodecTest`).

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

`io.github.jsenml:jsenml-cbor` is added the same way. The modules bring [`jsenml-api`](https://github.com/jsenml/jsenml-api)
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
