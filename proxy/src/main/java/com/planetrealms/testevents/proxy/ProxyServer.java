package com.planetrealms.testevents.proxy;

import org.jetbrains.annotations.NotNull;

import java.util.Set;

public record ProxyServer(@NotNull String serverId,
                          @NotNull Set<@NotNull String> players) {
}
