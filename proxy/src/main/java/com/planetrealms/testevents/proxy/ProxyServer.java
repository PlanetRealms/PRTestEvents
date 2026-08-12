package com.planetrealms.testevents.proxy;

import org.jetbrains.annotations.NotNull;
import com.planetrealms.protocol.server.ProtocolServerData;

import java.util.Set;

public record ProxyServer(@NotNull ProtocolServerData protocolData,
                          @NotNull Set<@NotNull String> players) {
}
