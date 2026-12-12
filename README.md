# DRV adapter

Java and Kotlin models and parsers for DRV regatta data in JSON, XML and CSV.
Build and run the fixture tests with JDK 17: `./gradlew build`.

## Use from Gradle

Releases are available without credentials from the public `maven` branch.
Each parser includes its corresponding model as a transitive dependency.

```kotlin
repositories {
    mavenCentral()
    maven {
        url = uri("https://raw.githubusercontent.com/Lubecker-Regattaverein-e-V/drv-adapter/maven/")
        content { includeGroup("de.luebeckregatta") }
    }
}

dependencies {
    implementation("de.luebeckregatta:drv-json-parser:2.1.0")
    implementation("de.luebeckregatta:drv-xml-parser:2.1.0")
    implementation("de.luebeckregatta:drv-csv-parser:2.1.0")
}
```

## Release

After pushing the source commit to GitHub, tag it with a new `versions/X.Y.Z`
version and push that tag to GitHub. For example, with GitHub as `origin`:

```sh
git tag versions/2.1.0
git push origin versions/2.1.0
```

GitHub Actions runs the tests and publishes all six modules. The release job
uses the built-in `GITHUB_TOKEN` and needs permission to create and update
the `maven` branch. Existing versions cannot be overwritten by the workflow.
Gradle derives the version from Git in both local and CI builds. To install
`2.1.0` locally, run `./gradlew publishToMavenLocal` from a clean checkout
of `versions/2.1.0`.
