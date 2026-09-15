package com.planetrealms.testevents.proxy.impl;

import com.planetrealms.event.impl.rabbitmq.rpc.RPCEvent;
import com.planetrealms.testevents.proxy.ProxyServer;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

import java.lang.reflect.Type;

@Getter
@RequiredArgsConstructor
public class GetPlayerServerEvent implements RPCEvent<ProxyServer> {
    private final @NotNull String originServerId;
    private final @NotNull String playerName;

    @Override
    public @NotNull Type getResponseType() {
        return ProxyServer.class;
    }
}