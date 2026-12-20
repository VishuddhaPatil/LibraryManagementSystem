
package com.library.util;

import java.util.logging.ConsoleHandler;
import java.util.logging.Level;
import java.util.logging.Logger;

public class LibraryLogger {

    private static final Logger LOGGER =
            Logger.getLogger("LibraryManagementSystem");

    static {
        LOGGER.setUseParentHandlers(false);

        ConsoleHandler handler = new ConsoleHandler();
        handler.setLevel(Level.ALL);

        LOGGER.addHandler(handler);
        LOGGER.setLevel(Level.ALL);
    }

    private LibraryLogger() {
        // Prevent object creation
    }

    public static Logger getLogger() {
        return LOGGER;
    }
}
