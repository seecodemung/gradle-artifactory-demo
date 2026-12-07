# Packages the JAR that Gradle already built (run ./gradlew build first, e.g. in your workflow).
FROM eclipse-temurin:27.0.1.1_4-jre

# Run as a non-root user
RUN useradd --system --uid 10001 appuser
WORKDIR /app
COPY build/libs/greeting-service-*-all.jar app.jar
USER appuser

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
