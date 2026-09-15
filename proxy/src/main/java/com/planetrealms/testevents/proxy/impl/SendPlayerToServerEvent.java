package com.planetrealms.testevents.proxy.impl;

import com.planetrealms.event.impl.rabbitmq.rpc.RPCEvent;
import com.planetrealms.testevents.proxy.ProxyServer;
import com.planetrealms.protocol.server.ProtocolServerType;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

import java.lang.reflect.Type;

@Getter
@RequiredArgsConstructor
public class SendPlayerToServerEvent implements RPCEvent<ProxyServer> {
    private final @NotNull String originServerId;
    private final @NotNull String playerName;
    private final @NotNull ProtocolServerType targetServerType;

    @Override
    public @NotNull Type getResponseType() {
        return ProxyServer.class;
    }
}