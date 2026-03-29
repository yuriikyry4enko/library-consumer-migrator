# Library Consumer Migrator

[![Gradle Plugin Portal](https://img.shields.io/gradle-plugin-portal/v/io.github.yuriikyry4enko.library-consumer-migrator?label=Gradle%20Plugin%20Portal)](https://plugins.gradle.org/plugin/io.github.yuriikyry4enko.library-consumer-migrator)
[![License](https://img.shields.io/badge/License-Apache%202.0-blue.svg)](LICENSE)

A Gradle plugin that automates the integration of consumer applications as Git submodules (or local symlinks) into library projects, enabling streamlined testing and development in a unified workspace.

## 🎯 Why Use This Plugin?

When developing a library (especially Kotlin Multiplatform), you often need to test it with a real consumer application. This plugin automates:

- ✅ Adding a consumer app as a Git submodule **or linking a local project**
- ✅ Cleaning up standalone project files
- ✅ Merging dependencies to root version catalog
- ✅ Configuring project settings automatically
- ✅ Multi-module detection and setup
- ✅ Custom version catalog source/target paths

## 📦 Installation

### Using Plugins DSL (Recommended)

Add to your library project's root `build.gradle.kts`:

```kotlin
plugins {
    id("io.github.yuriikyry4enko.library-consumer-migrator") version "0.1.1-alpha"
}
```

## 🚀 Quick Start

### Basic Usage (Command Line)

**From a Git repository:**

```bash
./gradlew migrateConsumerApp \
  -PsubmodulePath="https://github.com/username/consumer-app.git" \
  -PsubmoduleName="example-app" \
  -Pbranch="develop" \
  -PmodulesToInclude="composeApp,shared"
```

**From a local project directory:**

```bash
./gradlew migrateConsumerApp \
  -PsubmoduleName="example-app" \
  -PlocalProjectPath="/Users/me/projects/my-example-app"
```

### Configuration via Extension

Configure the plugin in your `build.gradle.kts` using one of the following modes:

**Git repository:**

```kotlin
libraryConsumerMigrator {
    submodulePath.set("https://github.com/username/consumer-app.git")
    submoduleName.set("example-app")
    branch.set("main") // Optional: defaults to repository's default branch
    modulesToInclude.set(listOf("composeApp", "shared")) // Optional: include specific modules
}
```

**Local project (symlink):**

```kotlin
libraryConsumerMigrator {
    submoduleName.set("example-app")
    localProjectPath.set("/Users/me/projects/my-example-app")
    // submodulePath and branch are ignored when localProjectPath is set
}
```

**Custom version catalog locations:**

```kotlin
libraryConsumerMigrator {
    submodulePath.set("https://github.com/username/consumer-app.git")
    submoduleName.set("example-app")
    versionCatalogSource.set("example-app/config/libs.versions.toml")
    versionCatalogTarget.set("gradle/libs.versions.toml")
}
```

Then run:

```bash
./gradlew migrateConsumerApp
```

## ⚙️ Configuration Reference

All properties can be set via the extension block or overridden at runtime with Gradle command-line flags.

| Property | CLI Flag | Required | Default | Description |
|---|---|---|---|---|
| `submodulePath` | `-PsubmodulePath` | If no `localProjectPath` | — | Git URL of the consumer app repository |
| `submoduleName` | `-PsubmoduleName` | No | `"example-application"` | Target directory name inside the root project |
| `branch` | `-Pbranch` | No | Repo default branch | Git branch to checkout; ignored when using `localProjectPath` |
| `modulesToInclude` | — | No | All modules with `build.gradle.kts` | Specific submodule names to include |
| `versionCatalogSource` | `-PversionCatalogSource` | No | `<submoduleName>/gradle/libs.versions.toml` | Relative path to the consumer app's version catalog |
| `versionCatalogTarget` | `-PversionCatalogTarget` | No | `gradle/libs.versions.toml` | Relative path to the root version catalog to merge into |
| `localProjectPath` | `-PlocalProjectPath` | If no `submodulePath` | — | Absolute path to a local project; linked as a symlink, overrides Git mode |

## 📝 Example Workflow

**Scenario: Testing Your KMP Library**

You're developing a Kotlin Multiplatform library and want to test it with a real Android/iOS app:

1. Apply the plugin to your library's `build.gradle.kts`
2. Configure it pointing to your test app repository (Git or local path)
3. Run migration: `./gradlew migrateConsumerApp`
4. **Develop:** Make changes to your library and immediately test in the integrated app
5. **Commit:** Git tracks both your library changes and the submodule reference

> **Note:** When using `localProjectPath`, the consumer app is linked as a symlink rather than added as a Git submodule. This is ideal for rapid local iteration without committing a submodule reference.

## 📄 License

This project is licensed under the Apache License 2.0 — see the [LICENSE](https://www.apache.org/licenses/LICENSE-2.0.txt) file for details.