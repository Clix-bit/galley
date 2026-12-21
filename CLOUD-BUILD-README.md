# CaoliuGallery: GitHub Actions cloud build

This package contains the extension module plus a manual GitHub Actions workflow.

## Important

This is **not a standalone Gradle project**. Copy the module directory `src/zh/caoliugallery/` and workflow file `.github/workflows/caoliugallery-debug.yml` into the root of a complete fork of `keiyoushi/extensions-source`. The repository root must contain `gradlew`, `settings.gradle.kts`, `gradle/`, `core/`, and the other upstream build files.

## Run from a phone

1. Create a private fork/repository based on `keiyoushi/extensions-source` (or use a private fork).
2. Upload/merge the complete contents of `src/zh/caoliugallery/` into the same path in that repository.
3. Upload `.github/workflows/caoliugallery-debug.yml` to the same path under `.github/workflows/`.
4. Commit the changes to the repository's default branch.
5. Open the repository's **Actions** tab, choose **Build CaoliuGallery debug APK**, tap **Run workflow**.
6. When the run succeeds, open the run page and download the `CaoliuGallery-debug-apk` artifact. GitHub may require signing in to download it.

No signing secrets are required for this debug build. Do not put GitHub passwords, personal access tokens, or signing keys in source files or chat.

## Current validation status

The workflow is based on the current Keiyoushi CI toolchain versions and the documented single-module Gradle task. Neither this workflow nor the Kotlin extension source has yet been executed in a real GitHub Actions run. A successful workflow run is required before treating the APK as build-verified. If compilation fails, share the failed step and error log (remove any private information) so the source can be corrected.
