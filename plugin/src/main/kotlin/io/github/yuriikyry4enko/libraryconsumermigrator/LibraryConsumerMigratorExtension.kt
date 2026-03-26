package io.github.yuriikyry4enko.libraryconsumermigrator

import org.gradle.api.provider.ListProperty
import org.gradle.api.provider.Property

/**
 * Extension for configuring the Library Consumer Migrator plugin.
 *
 * ### Git repository usage:
 * ```kotlin
 * libraryConsumerMigrator {
 *     submodulePath.set("https://github.com/user/consumer-app.git")
 *     submoduleName.set("my-example-app")
 *     branch.set("develop")
 * }
 * ```
 *
 * ### Local project usage:
 * ```kotlin
 * libraryConsumerMigrator {
 *     submoduleName.set("my-example-app")
 *     localProjectPath.set("/Users/me/projects/my-example-app")
 * }
 * ```
 *
 * ### With custom catalog locations:
 * ```kotlin
 * libraryConsumerMigrator {
 *     submodulePath.set("https://github.com/user/consumer-app.git")
 *     submoduleName.set("my-example-app")
 *     versionCatalogSource.set("my-example-app/config/libs.versions.toml")
 *     versionCatalogTarget.set("gradle/libs.versions.toml")
 * }
 * ```
 */
abstract class LibraryConsumerMigratorExtension {

    /**
     * Git repository path or URL of the consumer application to import.
     * Required if [localProjectPath] is not set.
     * Can be overridden via command line: -PsubmodulePath=<git-url>
     */
    abstract val submodulePath: Property<String>

    /**
     * Name of the target directory to create inside the root project.
     * Used as the submodule directory name when cloning from Git,
     * or as the symlink name when using [localProjectPath].
     * Can be overridden via command line: -PtargetDirectoryName=<name>
     * Default: "example-application"
     */
    abstract val submoduleName: Property<String>

    /**
     * Git branch to checkout in the submodule.
     * Optional. Uses the repository's default branch if not specified.
     * Ignored if [localProjectPath] is set.
     * Can be overridden via command line: -Pbranch=<branch>
     */
    abstract val branch: Property<String>

    /**
     * Modules to include from the submodule.
     * If empty, all modules with build.gradle.kts will be included.
     * Example: listOf("composeApp", "shared")
     */
    abstract val modulesToInclude: ListProperty<String>

    /**
     * Relative path (from rootDir) to the version catalog inside the submodule.
     * Can be overridden via command line: -PversionCatalogSource=<path>
     * Default: "<submoduleName>/gradle/libs.versions.toml"
     */
    abstract val versionCatalogSource: Property<String>

    /**
     * Relative path (from rootDir) to the root version catalog to merge into.
     * Can be overridden via command line: -PversionCatalogTarget=<path>
     * Default: "gradle/libs.versions.toml"
     */
    abstract val versionCatalogTarget: Property<String>

    /**
     * Absolute path to a local project directory to use instead of a Git repository.
     * If set, [submodulePath] and [branch] are ignored and the directory is linked
     * as a symlink inside the root project.
     * Can be overridden via command line: -PlocalProjectPath=<path>
     */
    abstract val localProjectPath: Property<String>

    init {
        submoduleName.convention("example-application")
    }
}