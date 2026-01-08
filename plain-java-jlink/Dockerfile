FROM eclipse-temurin:25.0.1_8-jdk as builder

# Copy source code and build
WORKDIR /src
COPY . .
# We use gradle for building inside docker as it deals with deps easily, or we can copy pre-built jar. 
# Plan said "use build/libs/app.jar", implying user builds locally.
# But for reproducibility, building inside is often friendlier if we assume context has wrapper?
# However, to match the "plain-java-full" which copied the jar, I should probably stick to copying the jar 
# IF I assume the user ran ./gradlew build first.
# BUT, `jlink` needs the JDK. The host might not have Java 25. 
# Implementation Plan said: "FROM eclipse-temurin:25 as builder ... COPY build/libs/app.jar /app.jar"
# So we assume the user builds the JAR locally with Java 25? 
# If the user doesn't have Java 25 locally, they can't build. 
# The user asked for "mvnw and gradlew included so whoever checks out... can run it without relying on local... installation".
# Maven wrapper downloads Maven, but Maven needs a JDK to run.
# So the user MUST have a JDK to run ./mvnw or ./gradlew.
# If they have Java < 25, they can't compile Java 25 code unless they use toolchains properly provisioned.
# Gradle toolchains can auto-provision. Maven toolchains usually need manual setup.
# Safest bet for the *Dockerfile* is to do the jlink step.
# For simplicity, I will assume the user has built the jar locally (or I can do a multi-stage build that compiles it too, but that takes longer).
# Let's start with assuming strict adherence to the simple plan: COPY build/libs/....jar.
# But wait, to run `jlink`, I need the JMODs. `eclipse-temurin:25` has them.
# The JAR must be built.
# I will use the `eclipse-temurin:25` image TO RUN jlink.
# I will copy the locally built Jar into it.

COPY build/libs/plain-java-jlink-1.0.0-SNAPSHOT.jar /app.jar

# Run jlink
# We need to put the jar on module path.
RUN jlink \
    --module-path /app.jar:$JAVA_HOME/jmods \
    --add-modules lazarius.borg.plain \
    --launcher runapp=lazarius.borg.plain/lazarius.borg.plain.App \
    --output /javaruntime \
    --strip-debug \
    --no-man-pages \
    --no-header-files \
    --compress zip-2

FROM debian:stable-slim
COPY --from=builder /javaruntime /javaruntime
ENTRYPOINT ["/javaruntime/bin/runapp"]
