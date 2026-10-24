package com.planetrealms.testevents.proxy;

import com.planetrealms.protocol.server.ProtocolServerType;
import org.jetbrains.annotations.NotNull;

import java.util.Set;

public record ServerSnapshot(
        @NotNull String serverId,
        @NotNull ProtocolServerType serverType,
        @NotNull String status,
        @NotNull Set<String> players
) {
}
