# Project Instructions

- Keep changes small and focused on the requested behavior. Do not refactor or add dependencies without a clear need.
- This is a Gradle Java 21 CLI application in `app/`.
- Preserve the existing package `spelkaraktär` and use `spelkaraktär.App` as the application entry point unless the task requires otherwise.
- Put production code in `app/src/main/java/` and JUnit 5 tests in `app/src/test/java/`.
- Use the Gradle wrapper from the repository root for validation: `.\gradlew.bat test` on Windows, or `./gradlew test` elsewhere.
- Prefer the narrowest relevant test or Gradle task after each change; run the full test task when shared behavior changes.
- Avoid changing generated Gradle setup comments or unrelated files.
