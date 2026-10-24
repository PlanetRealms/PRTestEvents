package com.planetrealms.testevents.backend;

import org.jetbrains.annotations.NotNull;

import java.util.UUID;

public record PlayerSnapshot(
        @NotNull UUID playerId,
        @NotNull String playerName,
        @NotNull String serverId,
        long money,
        boolean paymentsEnabled,
        int foodLevel,
        double health,
        double maxHealth,
        boolean allowFlight,
        @NotNull String gameMode,
        @NotNull String worldName,
        @NotNull String inventoryType,
        @NotNull String inventoryTitle
) {
}
