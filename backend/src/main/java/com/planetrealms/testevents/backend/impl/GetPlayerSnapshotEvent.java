package com.planetrealms.testevents.backend.impl;

import com.planetrealms.event.impl.rabbitmq.rpc.RPCEvent;
import com.planetrealms.testevents.backend.PlayerSnapshot;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

import java.lang.reflect.Type;

@Getter
@RequiredArgsConstructor
public final class GetPlayerSnapshotEvent implements RPCEvent<PlayerSnapshot> {
    private final @NotNull String originServerId;
    private final @NotNull String playerName;

    @Override
    public @NotNull Type getResponseType() {
        return PlayerSnapshot.class;
    }
}
