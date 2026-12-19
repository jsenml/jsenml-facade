# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog][keepachangelog], and this project adheres to [Semantic Versioning][semver].

## [Unreleased]

### Added

- Add `jsenml-json` with `SenmlJson` entry point for SenML JSON (`application/senml+json`).
- Add `jsenml-cbor` with `SenmlCbor` entry point for SenML CBOR (`application/senml+cbor`).
- Add discovery of codec backends via `java.util.ServiceLoader`, with a provider SPI per representation.
- Add encoding to and decoding from binary streams (`OutputStream`, `InputStream`) to the JSON codec and to the 
  `SenmlJson` and `SenmlCbor` entry points.
- Add contract tests of codecs (`AbstractSenmlJsonCodecTest`, `AbstractSenmlCborCodecTest`) for backends to copy.
- Support Java 8 - main sources are compiled with `--release 8`, the module descriptor is added as a multi-release JAR
  entry for Java 9+.

[keepachangelog]: https://keepachangelog.com/en/1.1.0/

[semver]: https://semver.org/spec/v2.0.0.html
