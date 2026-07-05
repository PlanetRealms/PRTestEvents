package com.planetrealms.testevents.proxy;

import com.planetrealms.event.impl.rabbitmq.rpc.RPCEvent;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

import java.lang.reflect.Type;

@Getter
@RequiredArgsConstructor
public class GetPlayerServerEvent implements RPCEvent<String> {
    private final @NotNull String originServerId;
    private final @NotNull String playerName;

    @Override
    public @NotNull Type getResponseType() {
        return String.class;
    }
}