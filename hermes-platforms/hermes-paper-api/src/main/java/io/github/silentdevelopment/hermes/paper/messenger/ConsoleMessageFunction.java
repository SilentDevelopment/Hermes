package io.github.silentdevelopment.hermes.paper.messenger;

import net.kyori.adventure.text.Component;
import org.jetbrains.annotations.ApiStatus;
import org.slf4j.event.Level;

/**
 * Function for sending a message to the console as a specific log type.
 */
public interface ConsoleMessageFunction {

    void send(Level level, Component message);

}