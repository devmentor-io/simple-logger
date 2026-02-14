package io.devmentor.learning.simplelogger;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class LoggerFactory {

  private static final Map<String, Logger> LOGGERS = new ConcurrentHashMap<>();
  private static final Logger ROOT_LOGGER = new Logger("ROOT");

  /*
    At least one logger must be specified — this is why we add the "ROOT" logger here.
    If other loggers have no specific logging level set, the ROOT logger's level will be used.
   */
  static {
    ROOT_LOGGER.setLevel(LogLevel.INFO);
    LOGGERS.put("ROOT", ROOT_LOGGER);
  }

  public static Logger getLogger(Class<?> clazz) {
    String fullyQualifiedName = clazz.getName();
    return getLogger(fullyQualifiedName);
  }

  /*
    Gets an existing logger from the map by key, or creates a new one and puts it in the map if it doesn't exist.
   */
  public static Logger getLogger(final String name) {
    return LOGGERS.computeIfAbsent(name, LoggerFactory::createLogger);
  }

  /*
    Here "name" is the fully qualified name of the class, e.g. "io.devmentor.learning.SimpleTestApplication".
   */
  private static Logger createLogger(String name) {
    Logger logger = new Logger(name);

    Logger parent = findParentLogger(name);
    logger.setParent(parent);

    return logger;
  }

  /*
    Finds the closest parent logger by progressively trimming the name segments.
    E.g. for "io.devmentor.learning.SimpleTestApplication", it tries "io.devmentor.learning", then "io.devmentor", etc.
   */
  private static Logger findParentLogger(String name) {
    int lastDot = name.lastIndexOf('.');

    // "SimpleTestApplication" returns -1
    while (lastDot > 0) {
      // "io.devmentor.learning"
      String parentName = name.substring(0, lastDot);
      Logger parent = LOGGERS.get(parentName);  // tries to get by "io.devmentor.learning"

      if (parent != null) {
        return parent;
      }

      // "io.devmentor" and so on
      lastDot = parentName.lastIndexOf('.');
    }

    // if no parent is found, the ROOT logger will be returned
    return ROOT_LOGGER;
  }
}
