# Simple Logger

A simple logging framework built from scratch in Java for educational purposes.
Demonstrates key logging concepts: log levels, logger hierarchy, parent resolution,
and thread-safe logger caching with `ConcurrentHashMap`.

## Project Structure

```
src/main/java/io/devmentor/learning/
├── simplelogger/
│   ├── LogLevel.java        — enum defining TRACE, DEBUG, INFO, WARN, ERROR levels
│   ├── Logger.java          — core logger with level-based filtering and parent hierarchy
│   └── LoggerFactory.java   — thread-safe factory that creates, caches, and resolves loggers
├── SimpleTestApplication.java    — basic usage example with the default INFO level
└── AdvancedTestApplication.java  — example of setting a custom level for an entire package
```

## Key Concepts

### Log Levels

Five levels ordered from most to least verbose:

| Level | Description |
|-------|-------------|
| TRACE | Fine-grained debug information |
| DEBUG | General debugging information |
| INFO  | Informational messages (default) |
| WARN  | Potentially harmful situations |
| ERROR | Error events |

A message is only printed if its level is **equal to or less verbose** than the logger's effective level.
For example, if the effective level is `INFO`, then `INFO`, `WARN`, and `ERROR` messages will be printed,
while `TRACE` and `DEBUG` will be suppressed.

### Logger Hierarchy

Loggers form a hierarchy based on their fully qualified name, using `.` as a separator — just like packages in Java.
When a logger has no explicit level set, it walks up the hierarchy to find the nearest parent with a level configured.
If none is found, the `ROOT` logger's level (`INFO`) is used.

For example, creating a logger for `com.myapp.service.UserService` will automatically link it to a
`com.myapp.service` parent logger if one exists, allowing you to control the logging level for an entire
package in a single place.

### Thread Safety

`LoggerFactory` uses a `ConcurrentHashMap` to safely handle concurrent logger creation from multiple threads.
New loggers are created via `computeIfAbsent`, ensuring that each name maps to exactly one `Logger` instance.

## Requirements

- Java 17+
- Maven

## Usage

Run either of the two example applications:

```bash
# Basic example — uses the default INFO level
mvn compile exec:java -Dexec.mainClass="io.devmentor.learning.SimpleTestApplication"

# Advanced example — sets DEBUG level for a specific package
mvn compile exec:java -Dexec.mainClass="io.devmentor.learning.AdvancedTestApplication"
```

### Sample Output

```
2026-02-13T12:33:10.675385900 INFO  [io.devmentor.learning.SimpleTestApplication] - Calling SimpleTestApplication.main() method
2026-02-13T12:33:10.682531200 ERROR [io.devmentor.learning.SimpleTestApplication] - Something wrong happened in SimpleTestApplication.main()
```
