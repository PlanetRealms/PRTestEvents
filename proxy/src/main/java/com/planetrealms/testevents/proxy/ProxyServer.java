package com.planetrealms.testevents.proxy;

import com.planetrealms.protocol.server.ProtocolServerType;
import org.jetbrains.annotations.NotNull;

import java.util.Set;

public record ProxyServer(@NotNull String serverId,
                          @NotNull ProtocolServerType serverType,
                          @NotNull Set<@NotNull String> players) {
}
