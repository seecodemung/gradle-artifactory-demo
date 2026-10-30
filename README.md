# Github Actions/Gradle/Artifactory - Demo

# greeting-service

A tiny Java 21 HTTP service built with Gradle. It exists to give the demo Github actions workflow demo something real to build, test, scan, package and publish.

| Endpoint | Response |
|---|---|
| `GET /health` | `{"status":"ok"}` |
| `GET /hello?name=Jon` | `{"message":"Hello, Jon!"}` |

## Build and run locally

```bash
./gradlew build                 # compile, run unit tests, build JARs
./gradlew build -Pversion=1.2.3 # set the version (e.g. from a git tag in CI)
java -jar build/libs/greeting-service-*-all.jar
curl localhost:8080/hello?name=Jon
```

## Container image

```bash
./gradlew build
docker build -t greeting-service:local .
docker run -p 8080:8080 greeting-service:local
```

## Build outputs

- `build/libs/greeting-service-<version>.jar`: the app only (what you'd publish to Artifactory as a Maven artifact)
- `build/libs/greeting-service-<version>-all.jar`: runnable "fat" JAR with dependencies (what the Dockerfile packages)
- `build/test-results/test/*.xml`: JUnit reports (useful for test-report actions in CI)
