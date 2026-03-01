# AGENTS.md

## Cursor Cloud specific instructions

### Project overview

Alibaba Sentinel v1.8.4 — a Java flow control, circuit breaking, and system adaptive protection library for microservices. Multi-module Maven project (~40+ sub-modules). The only runnable service is the **Sentinel Dashboard** (Spring Boot web UI on port 8080).

### Java version

The project targets Java 8 source/target. JDK 11 is installed and configured as `JAVA_HOME` (`/usr/lib/jvm/java-11-openjdk-amd64`). **Do not use JDK 21** for running tests — PowerMock-based tests fail due to Java module system restrictions (`--add-opens` issues). JDK 21 can compile the project but cannot run tests.

### Build & test commands

- **Full build (skip tests):** `mvn clean install -DskipTests -B`
- **Run core tests:** `mvn test -pl sentinel-core -B`
- **Run dashboard tests:** `mvn test -pl sentinel-dashboard -B`
- **PMD lint check:** `mvn pmd:check -pl sentinel-core -B` (or omit `-pl` for all modules)
- **Package dashboard:** `mvn clean package -DskipTests -B -pl sentinel-dashboard`

### Running the Sentinel Dashboard

```bash
java -Dserver.port=8080 \
  -Dcsp.sentinel.dashboard.server=localhost:8080 \
  -Dproject.name=sentinel-dashboard \
  -jar sentinel-dashboard/target/sentinel-dashboard.jar
```

Default login credentials: `sentinel` / `sentinel`. The dashboard monitors itself once started.

### Dashboard frontend

The AngularJS 1.x frontend assets are **pre-built** in `sentinel-dashboard/src/main/webapp/resources/dist/`. You do not need to run `npm install` or `gulp build` for the dashboard to work. Only rebuild frontend assets if modifying the AngularJS source files under `sentinel-dashboard/src/main/webapp/resources/app/`.

### External service dependencies

All external services (Nacos, ZooKeeper, Redis, Apollo, Consul, etcd, etc.) are **optional**. They are only needed when testing specific datasource extension modules or demo applications. The core library and dashboard work standalone.
