# jlink Demonstrator Project

This project demonstrates the benefits of using `jlink` to create custom Java runtimes, specifically focusing on container image size, startup time, and memory usage.

It contains 4 sub-projects:

1.  **plain-java-full**: A simple "Hello World" Java application running on a full `eclipse-temurin:25.0.1_8-jre` Docker image.
2.  **plain-java-jlink**: The same "Hello World" application running on a custom, minimal runtime created with `jlink`.
3.  **springboot-full**: A Spring Boot Web application running on a full `eclipse-temurin:25.0.1_8-jre` Docker image.
4.  **springboot-jlink**: The same Spring Boot Web application running on a custom, minimal runtime created with `jlink`.

## Prerequisites

- **Java 25**: Required to build the projects locally.
- **Docker**: Required to build and run the container images.

## Building the Projects

Each project contains both Maven and Gradle build files. You can use the included wrappers.

### Using Maven
Navigate to any project directory and run:
```bash
./mvnw clean package
```

### Using Gradle
Navigate to any project directory and run:
```bash
./gradlew build
```

## Building Docker Images

After building the JAR files (artifacts will be in `build/libs/`), you can build the Docker images.

**Note**: The Dockerfiles assume the JARs are located in `build/libs/`. Both Maven and Gradle builds are configured to output artifacts to this directory.

Execute the following commands from the project root:

```bash
# Plain Java - Full
docker build -t plain-java-full ./plain-java-full

# Plain Java - Jlink
docker build -t plain-java-jlink ./plain-java-jlink

# Spring Boot - Full
docker build -t springboot-full ./springboot-full

# Spring Boot - Jlink
docker build -t springboot-jlink ./springboot-jlink
```

## Running the Applications

### Plain Java
```bash
docker run --name plain-full -d plain-java-full
docker run --name plain-jlink -d plain-java-jlink
```
Check logs:
```bash
docker logs plain-full
docker logs plain-jlink
```
(They will sleep for 5 minutes to allow inspection).

### Spring Boot
```bash
docker run --name boot-full -p 8080:8080 -d springboot-full
docker run --name boot-jlink -p 8081:8080 -d springboot-jlink
```

### Accessing the Ednpoints
**Full Runtime (Port 8080):**
```bash
curl localhost:8080/hello
```
**Jlink Runtime (Port 8081):**
```bash
curl localhost:8081/hello
```

## Measuring Metrics

Use the table below to record your findings.

| Metric | Plain Java (Full) | Plain Java (Jlink) | Spring Boot (Full) | Spring Boot (Jlink) |
| :--- | :--- | :--- | :--- | :--- |
| **Image Size** | | | | |
| **Startup Time** | | | | |
| **Memory Usage** | | | | |

### How to measure:

**Image Size:**
```bash
docker images | grep plain
docker images | grep springboot
```

**Startup Time:**

*Spring Boot:*
Check the application logs for the "Started ..." line.
```bash
docker logs boot-full | grep "Started DemoApplication"
docker logs boot-jlink | grep "Started DemoApplication"
```

*Plain Java:*
Since the app starts instantly, you can measure the command execution time (press Ctrl+C after "Hello World" appears):
```bash
time docker run --rm plain-java-full
time docker run --rm plain-java-jlink
```

**Memory Usage:**
```bash
docker stats
```
Check the `MEM USAGE` column for the running containers.
