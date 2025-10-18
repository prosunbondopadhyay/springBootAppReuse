# Spring Boot Reuse Sample

This sample shows how to build a Spring Boot service (`MainSpringApp`) that reuses components packaged in two separate Spring Boot–friendly libraries (`libA` and `libB`). The multi-module Maven build produces a single executable JAR that is ready to deploy to SAP BTP Cloud Foundry while keeping the libraries independently buildable and reusable.

## Project Layout

```
springBootReuse
├── pom.xml                       # Parent Maven project tying all modules together
├── MainSpringApp                 # Spring Boot web service
│   ├── pom.xml
│   ├── manifest.yml              # Deployment manifest for Cloud Foundry
│   └── src/...
├── reuseAppLib
│   ├── libA                      # Greeting-related reusable components
│   │   └── pom.xml
│   └── LibB                      # Environment metadata reusable components
│       └── pom.xml
└── README.md
```

### Modules at a Glance

| Module | Description | Key Artifacts |
| --- | --- | --- |
| `reuseAppLib/libA` | Provides `GreetingService`, a configurable message builder that other services can inject. | `GreetingService`, simple unit tests. |
| `reuseAppLib/LibB` | Exposes `EnvironmentInfoService`, summarising active profiles and Cloud Foundry hints. | `EnvironmentInfoService`, `EnvironmentDetails` record, unit tests. |
| `MainSpringApp` | REST API that combines both libraries and exposes `/api/info`. Adds deployment manifest for SAP BTP Cloud Foundry. | `MainSpringAppApplication`, `InfoController`, `InfoResponse`, slice test using `TestRestTemplate`. |

The parent `pom.xml` manages shared Spring Boot dependency versions, Java version (17), and wiring between the modules.

## Prerequisites

- JDK 17 (or newer) available on your `PATH` (`java -version`).
- Internet access for Maven to download dependencies.
- Optional: Cloud Foundry CLI (`cf`) if you plan to deploy to SAP BTP.

> **Tip:** A Maven wrapper (`mvnw` / `mvnw.cmd`) is included. The wrapper downloads Maven 3.9.6 automatically on first use, so you do not need a pre-installed Maven distribution.

## Building Everything

Run the build from the repository root:

```powershell
mvn -q clean package
```

If you prefer to use the Maven Wrapper instead:

```powershell
.\mvnw.cmd clean package
```

or on macOS/Linux:

```bash
./mvnw clean package
```

This command compiles both libraries, runs their tests, and finally builds `MainSpringApp/target/main-spring-app-1.0.0-SNAPSHOT.jar`, a Spring Boot fat JAR that already contains the reusable libraries.

## Building Modules Individually

Each library compiles on its own. Examples:

```powershell
mvn -q -pl reuseAppLib/libA clean package
mvn -q -pl reuseAppLib/LibB clean package
```

If you prefer the Maven Wrapper:

```powershell
.\mvnw.cmd -pl reuseAppLib/libA clean package
.\mvnw.cmd -pl reuseAppLib/LibB clean package
```

The `-pl` (projects list) switch tells Maven to build only the requested module. Use `-am` to additionally build required dependencies.

## Running Locally

Package the project and start the main service:

```powershell
mvn -q -pl MainSpringApp -am spring-boot:run
```

If you prefer the Maven Wrapper:

```powershell
.\mvnw.cmd -pl MainSpringApp -am spring-boot:run
```

Then open http://localhost:8080/api/info?name=Chris to see combined output from `libA` and `libB`:

```json
{
  "greeting": "Hello Chris! Welcome to SAP BTP Reuse Demo on 2024-10-17.",
  "environment": {
    "applicationName": "main-spring-app",
    "activeProfiles": "default",
    "zoneId": "Europe/Berlin",
    "timestamp": "2024-10-17T19:15:00.123",
    "cloudFoundryDetected": false
  }
}
```

## Deploying to SAP BTP Cloud Foundry

1. Build the fat JAR:
   ```powershell
   .\mvnw.cmd -pl MainSpringApp -am clean package
   ```
2. Log in to your BTP Cloud Foundry space:
   ```powershell
   cf login -a https://api.cf.<region>.hana.ondemand.com
   ```
3. Push using the provided manifest:
   ```powershell
   cf push -f MainSpringApp/manifest.yml
   ```

The manifest configures memory limits and points to the packaged JAR. Adjust the application name, instances, or environment variables as required (for example, to set `liba.product-name` or to disable automatic reconfiguration).

### Cloud Foundry Awareness

`EnvironmentInfoService` checks for the `VCAP_APPLICATION` environment variable to determine if the app is running on Cloud Foundry. The `/api/info` endpoint reflects this flag so you can verify the runtime environment after deployment.

## Testing Strategy

- `libA` and `LibB` ship with focused unit tests.
- `MainSpringApp` includes a lightweight slice test that boots the web layer on a random port and calls the `/api/info` endpoint.
- Extend with more integration tests as you grow the reusable libraries.

## Next Steps

- Convert libraries into full Spring Boot starters by exporting auto-configuration metadata if you want true drop-in reuse across microservices.
- Add CI/CD automation (GitHub Actions, Jenkins, etc.) to execute `./mvnw clean verify` and `cf push`.
- Enrich `EnvironmentInfoService` to parse `VCAP_APPLICATION` JSON for organization/space details or bind SAP BTP services via `VCAP_SERVICES`.
