package io.devmentor.learning.simplelogger;

public enum LogLevel {

  TRACE,
  DEBUG,
  INFO,
  WARN,
  ERROR;

  /*
    We use this method to check if "other" is enabled relative to this.
    Let's say the actual logging level ("this" pointer) set for the class is INFO.
    But we try to log at DEBUG level ("other" pointer). In this case the method returns "false"
    and the message will not be logged.
   */
  public boolean isEnabled(LogLevel other) {
    return other.ordinal() >= this.ordinal();
  }
}
