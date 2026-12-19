# Security Policy

## Supported Versions

Security fixes are released for the latest minor version of the current major version line:

| Version | Supported |
|---------|-----------|
| `1.x`   | yes       |

Pre-release versions (milestones and release candidates) are not supported. When a new major version is released, the
previous one is supported for 6 months, announced in the release notes.

## Reporting a Vulnerability

If you believe you have found a security issue in **`jsenml-json`** or **`jsenml-cbor`**, please **do not open a public
GitHub Issue**. Report it privately via [GitHub Security Advisories][advisories] ("Report a vulnerability" on the
Security tab).

Please include:

- version of the library and Java runtime, and the backend in use,
- sample code or a minimal reproduction, including the input (SenML JSON or CBOR) that triggers the problem,
- details explaining the vulnerability and its impact.

You can expect an acknowledgement within 7 days. Fixes are prepared privately and released together with a published
advisory that credits the reporter, unless they prefer to stay anonymous.

## Scope

In scope are flaws of the modules in this repository, for example:

- selection of a codec backend that a user did not choose, from backends discovered with `java.util.ServiceLoader`,
- errors in the mapping of SenML to JSON or CBOR that lead to a pack being read or written differently from its
  meaning (labels, units, number formats).

## Not considered a security issue

- **Parsing of JSON or CBOR.** These modules have no parser: decoding is done by a backend. Issues in the parsers belong
  to the backend in use and to the library it is built on.
- **Untrusted classpath.** Backends are discovered on the classpath, so an application that puts untrusted JARs on it
  has a bigger problem than the choice of a codec.
- Misconfiguration or misuse in applications, e.g. skipping `resolve` for packs received from the network.
- Vulnerabilities in upstream libraries or the Java runtime that are not caused by this project.

[advisories]: https://github.com/jsenml/jsenml-facade/security/advisories/new
