package io.devmentor.learning;

import io.devmentor.learning.simplelogger.LogLevel;
import io.devmentor.learning.simplelogger.Logger;
import io.devmentor.learning.simplelogger.LoggerFactory;

public class AdvancedTestApplication {

  /*
    Here we're setting a specific logging level for the entire package "com.myapp.service",
    so this logging level will be propagated to all nested packages and classes, including UserService.
   */
  public static void main(String[] args) {
    Logger serviceLogger = LoggerFactory.getLogger("com.myapp.service");
    serviceLogger.setLevel(LogLevel.DEBUG);

    Logger userService = LoggerFactory.getLogger("com.myapp.service.UserService");

    userService.trace("Trace enabled!");  // <- it won't be logged as TRACE is a more verbose level than DEBUG
    userService.debug("Debug enabled!");  // <- we're at this logging level
    userService.info("Info enabled!");    // <- it will be logged as INFO is a less verbose level than DEBUG
  }
}