# PRTestEvents

PRTestEvents is a small multi-project Gradle setup for testing and publishing event contracts used by PlanetRealms services.

The project contains event definitions for the **backend** and **proxy** sides. These events are intended to be consumed by `TestOrchestration`, which will implement the actual probing flow around them.

The general idea is:
- `TestOrchestration` project posts these test events.
- The backend and proxy implementations react to those events.
- The plugins then return responses to the probing logic, so the orchestration layer can verify that the expected behavior happened.

## Subprojects

### `backend`
Contains test event contracts related to the backend side of the system.

### `proxy`
Contains test event contracts related to the proxy side of the system.

## Build

From the project root, build everything with:

```bash
./gradlew build publishToMavenLocal
```
This will also put it in your local .m2 repository so that other projects can depend on it.

## Notes

This repository is mainly a shared contract module setup rather than a standalone runnable application. The root project exists only to coordinate the two subprojects and shared Gradle configuration.
