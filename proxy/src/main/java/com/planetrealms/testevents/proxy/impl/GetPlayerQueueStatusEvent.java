package com.planetrealms.testevents.proxy.impl;

import com.planetrealms.event.impl.rabbitmq.rpc.RPCEvent;
import com.planetrealms.testevents.proxy.PlayerQueueStatus;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

import java.lang.reflect.Type;

@Getter
@RequiredArgsConstructor
public class GetPlayerQueueStatusEvent
        implements RPCEvent<PlayerQueueStatus> {

    private final @NotNull String originServerId;
    private final @NotNull String playerName;

    @Override
    public @NotNull Type getResponseType() {
        return PlayerQueueStatus.class;
    }
}