package io.devmentor.learning.simplelogger;

import java.time.LocalDateTime;

public class Logger {

  private final String name;
  private LogLevel level;
  private Logger parent;

  /*
    This is the only mandatory parameter for the logger — its name.
    Example: "io.devmentor.learning.SimpleTestApplication". It's the fully qualified name of the class being logged.
   */
  public Logger(String name) {
    this.name = name;
  }

  /*
    The LoggerFactory sets the parent for the logger.
   */
  public void setParent(Logger parent) {
    this.parent = parent;
  }

  /*
    Use this method to set a specific logging level for this logger.
   */
  public void setLevel(LogLevel level) {
    this.level = level;
  }

  public void trace(String message) {
    log(LogLevel.TRACE, message);
  }

  public void debug(String message) {
    log(LogLevel.DEBUG, message);
  }

  public void info(String message) {
    log(LogLevel.INFO, message);
  }

  public void warn(String message) {
    log(LogLevel.WARN, message);
  }

  public void error(String message) {
    log(LogLevel.ERROR, message);
  }

  /*
    Logs the message only if the specified level is enabled
   */
  private void log(LogLevel level, String message) {
    LogLevel effectiveLevel = getEffectiveLevel();

    // log only if the specified level is enabled
    if (!effectiveLevel.isEnabled(level)) {
      return;
    }

    // 2026-02-13T12:33:10.675385900 INFO  [io.devmentor.learning.SimpleTestApplication] - Calling SimpleTestApplication.main() method
    System.out.printf(
        "%s %-5s [%s] - %s%n",
        LocalDateTime.now(),
        level,
        name,
        message
    );
  }

  /*
    Tries to recursively find the effective logging level. If no specific level is found along the hierarchy, the ROOT level will be used.
   */
  private LogLevel getEffectiveLevel() {
    // return the logging level if it is set for this Logger
    if (level != null) {
      return level;
    }
    // try to find the parent's logging level if none is set for this logger
    if (parent != null) {
      return parent.getEffectiveLevel();
    }

    return LogLevel.INFO; // default logging level
  }
}
