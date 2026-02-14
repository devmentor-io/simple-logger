package io.devmentor.learning;

import io.devmentor.learning.simplelogger.Logger;
import io.devmentor.learning.simplelogger.LoggerFactory;

public class SimpleTestApplication {

  private static final Logger log = LoggerFactory.getLogger(SimpleTestApplication.class);

  /*
    The default logging level is INFO, so we will see only the last two logs in the console.
    Here is the logging hierarchy for reference:
      TRACE
      DEBUG
      INFO  <- we're at this logging level
      WARN  <- so it's included
      ERROR <- and this is included as well
   */
  public static void main(String[] args) {
    log.trace("Entering SimpleTestApplication.main() method with no arguments");
    log.info("Calling SimpleTestApplication.main() method");
    log.error("Something wrong happened in SimpleTestApplication.main()");
  }
}