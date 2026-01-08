FROM eclipse-temurin:25.0.1_8-jdk as builder

WORKDIR /app

# Extract the jar to inspect dependencies if needed, or just blindly add common Spring Boot modules.
# Spring Boot is notoriously hard to fully modularize. 
# Strategy: create a custom JRE with modules required by Spring Boot infrastructure, 
# then run the fat jar (or exploded jar) on top of it.
# Common modules for Spring Web: java.base, java.logging, java.naming, java.desktop, java.management, java.security.jgss, java.instrument ...
# A safer bet that saves meaningful space vs full JDK but supports Spring:
# use `jdeps` on the jar?
# For instructions sake, I will explicitly list modules that are typical for Spring Boot Web.
# java.base,java.logging,java.naming,java.desktop,java.management,java.security.jgss,java.instrument,java.sql,jdk.unsupported

RUN jlink \
    --add-modules java.base,java.logging,java.naming,java.desktop,java.management,java.security.jgss,java.instrument,java.sql,jdk.unsupported \
    --output /javaruntime \
    --strip-debug \
    --no-man-pages \
    --no-header-files \
    --compress zip-2

FROM debian:stable-slim
COPY --from=builder /javaruntime /javaruntime
COPY build/libs/springboot-jlink-0.0.1-SNAPSHOT.jar /app.jar
ENTRYPOINT ["/javaruntime/bin/java", "-jar", "/app.jar"]
