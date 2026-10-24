package com.planetrealms.testevents.backend.impl;

import com.planetrealms.event.impl.rabbitmq.rpc.RPCEvent;
import com.planetrealms.testevents.backend.PlayerSnapshot;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.lang.reflect.Type;

/**
 * Test-only state setup. The backend subscribes only when test mode is enabled.
 * Null fields leave the existing value unchanged.
 */
@Getter
@RequiredArgsConstructor
public final class SetPlayerTestStateEvent implements RPCEvent<PlayerSnapshot> {
    private final @NotNull String originServerId;
    private final @NotNull String playerName;
    private final @Nullable Long money;
    private final @Nullable Boolean paymentsEnabled;
    private final @Nullable Integer foodLevel;
    private final @Nullable Double health;

    @Override
    public @NotNull Type getResponseType() {
        return PlayerSnapshot.class;
    }
}
