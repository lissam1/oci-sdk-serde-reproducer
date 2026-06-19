# OCI SDK `@SdkImport` Serde Reproducer

This is a minimal Micronaut project generated with `mn` that reproduces an `@SdkImport` model package issue.

The fake OCI SDK shape mirrors the reported package layout:

- Client: `com.oracle.health.ehrc.organizer.OrganizerClient`
- Requests: `com.oracle.health.ehrc.organizer.client.requests`
- Responses: `com.oracle.health.ehrc.organizer.client.responses`
- Models: `com.oracle.health.ehrc.organizer.client.model`

The app only declares:

```java
@SdkImport(OrganizerClient.class)
```

There is no manual `@SerdeImport` for `Practitioner`.

## Expected Behavior

`@SdkImport(OrganizerClient.class)` should generate a `@SerdeImport` for:

```text
com.oracle.health.ehrc.organizer.client.model
```

Then `Practitioner` should have a Micronaut bean introspection, which is what Micronaut Serialization requires.

## Reproduce

Use JDK 21 if your default JDK is newer than Gradle/Kotlin supports:

```bash
cd oci-sdk-serde-reproducer
JAVA_HOME=$(/usr/libexec/java_home -v 21) ./gradlew test
```

Against the current broken behavior, the test fails with the assertion that no `Practitioner` introspection exists because `@SdkImport` imports:

```text
com.oracle.health.ehrc.organizer.model
```

instead of:

```text
com.oracle.health.ehrc.organizer.client.model
```

After the fix in `SdkImportVisitor`, the same test passes.
