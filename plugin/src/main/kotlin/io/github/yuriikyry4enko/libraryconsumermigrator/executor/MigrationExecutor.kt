package io.github.yuriikyry4enko.libraryconsumermigrator.executor

import io.github.yuriikyry4enko.libraryconsumermigrator.operations.DependencyMerger
import io.github.yuriikyry4enko.libraryconsumermigrator.operations.FileOperations
import io.github.yuriikyry4enko.libraryconsumermigrator.operations.GitOperations
import io.github.yuriikyry4enko.libraryconsumermigrator.operations.ProjectUpdater
import org.gradle.api.Project
import org.gradle.api.logging.Logger

/**
 * Orchestrates the migration process by coordinating different operations.
 */
class MigrationExecutor(
    private val project: Project,
    private val logger: Logger
) {
    private val gitOperations    = GitOperations(project, logger)
    private val fileOperations   = FileOperations(project, logger)
    private val dependencyMerger = DependencyMerger(project, logger)
    private val projectUpdater   = ProjectUpdater(project, logger)

    /**
     * @param submodulePath      Git repository URL or path. Null if localProjectPath is set.
     * @param submoduleName      Name of the submodule directory
     * @param branch             Optional Git branch. Ignored if localProjectPath is set.
     * @param localProjectPath   Absolute path to a local project. If set, Git ops are skipped.
     * @param versionCatalogSource  Relative path (from rootDir) to the submodule's version catalog
     * @param versionCatalogTarget  Relative path (from rootDir) to the root version catalog
     */
    fun execute(
        submodulePath: String?,
        submoduleName: String,
        branch: String?,
        localProjectPath: String?,
        versionCatalogSource: String,
        versionCatalogTarget: String
    ): Result<Unit> = runCatching {
        if (localProjectPath != null) {
            gitOperations.linkLocalProject(localProjectPath, submoduleName)
        } else {
            gitOperations.addSubmodule(submodulePath!!, submoduleName, branch)
        }
        fileOperations.removeStandaloneFiles(submoduleName)
        dependencyMerger.mergeDependencies(versionCatalogSource, versionCatalogTarget)
        projectUpdater.updateProjectFiles(submoduleName)
    }
}