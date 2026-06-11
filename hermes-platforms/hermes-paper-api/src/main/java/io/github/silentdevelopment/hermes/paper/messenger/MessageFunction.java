package io.github.silentdevelopment.hermes.paper.messenger;

import net.kyori.adventure.text.Component;
import org.jetbrains.annotations.ApiStatus;

import java.util.UUID;

/**
 * Function for sending a message to a receiver.
 */
public interface MessageFunction {

    void send(UUID receiver, Component message);

}