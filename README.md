# Google Pub/Sub Trace Propagation POC

This project demonstrates trace propagation in Google Cloud Pub/Sub messaging using Apache Camel and OpenTelemetry. It shows how to maintain distributed tracing context across message boundaries, enabling end-to-end observability in asynchronous messaging systems.

## Prerequisites

- Java 21
- Docker and Docker Compose
- Gradle 8.10+

## Setup and Running

### Using Docker Compose

1. Clone the repository:
   ```
   git clone <repository-url>
   cd ac-poc-pubsub-trace-propergation
   ```

2. Build and run the application with Docker Compose:
   ```
   docker-compose up -d
   ```

   This will start:
   - Google Cloud Pub/Sub emulator
   - Setup service to create topics and subscriptions
   - OpenTelemetry Collector
   - The application itself

### Using Gradle

1. Start the required services:
   ```
   docker-compose up -d pubsub-emulator-1 setup-pubsub-1 otel-collector-1
   ```

2. Run the application:
   ```
   ./gradlew bootRun
   ```

## Trace Context Propagation

The W3C Trace Context specification defines a standard format for propagating trace context across service boundaries. This application uses the "traceparent" header format:

```
traceparent: 00-<trace-id>-<span-id>-<trace-flags>
```

Where:
- `00` is the version
- `<trace-id>` is a 32-character hex string identifying the whole trace
- `<span-id>` is a 16-character hex string identifying the parent span
- `<trace-flags>` is a 2-character hex string, where `01` means sampled

## Dependencies

- Spring Boot 3.5.4
- Apache Camel 4.14.0
- Google Cloud Pub/Sub
- OpenTelemetry

## Development

### Building

```
./gradlew build
```

### Testing

```
./gradlew test
```

### Docker Image

```
docker build -t pubsub-trace-propergation .
```
