# `jsenml-facade` - Agent Instructions

SenML representations (`jsenml-json`, `jsenml-cbor`) of JSenML; backends live in other repositories.

`jsenml-facade` is one of several JSenML repositories (`jsenml-api`, `jsenml-facade`, `jsenml-jackson`, `jsenml-jackson2`,
`jsenml-gson`, `jsenml-spring`) that consume each other as published artifacts.

## Design Rules

- Main sources are Java 8 (`--release 8`) and `module-info.java` is in `src/main9/java`, compiled with Java 9 into a
  multi-release JAR. Never use Java 9+ API or syntax in main sources (`List.of`, `var`, records, switch expressions,
  pattern matching for `instanceof`, `@Serial`, ...). Tests are Java 17.
- One module per SenML content type (`jsenml-json`, `jsenml-cbor`), with its own codec interface, provider
  SPI (`io.github.jsenml.<format>.spi`) and entry point (`SenmlJson`, ...). Never add a format switch/parameter to an
  existing codec, never put format-specific API into `jsenml-api` (another repository).
- Modules must stay free of serialization library dependencies; they depend on `jsenml-api` only.
- Backends must produce identical output. Shared behavior is tested in `AbstractSenml<Format>CodecTest` (`src/test/java`
  of the format module) - extend them instead of duplicating tests per backend. They and `RfcExamples` (from
  `jsenml-api`) are copied into the test sources of `jsenml-jackson`, `jsenml-jackson2` and `jsenml-gson`: after changing
  them, update the copies there.
- No Java records in public API.

## Documentation

- `README.md` stays short: overview, installation and a few minimal use cases.
- Full documentation is in `docs/`, published to the GitHub wiki (`.github/workflows/wiki.yml`). Update the affected
  pages in the same change as the behavior they describe; link pages as `./Page.md`, pages of other repositories as
  `https://github.com/jsenml/<repository>/wiki/<Page>` and files outside `docs/` with absolute GitHub URLs.

## Build

```shell
./gradlew  # default: spotlessApply build (preferred)
```

Upstream repositories are resolved from the local Maven repository only: run `./gradlew publishToMavenLocal` in them
before building this one, also after changing them. Upstream versions are in
`gradle/libs.versions.toml`.

Let `spotlessApply` handle all formatting - never format manually.

## Coding Rules

- Always use braces for `if`/`for`/`while`, even for single statements.
- No self-explaining comments - only add comments for non-obvious context.

## Test Conventions

- No `// given`, `// when`, `// then` section comments.
- Cover both positive and negative cases.
