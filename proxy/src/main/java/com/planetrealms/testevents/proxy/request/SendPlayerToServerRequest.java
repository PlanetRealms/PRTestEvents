package com.planetrealms.testevents.proxy.request;

import com.planetrealms.event.impl.rabbitmq.rpc.RPCRequest;
import com.planetrealms.protocol.server.ProtocolServerType;
import com.planetrealms.testevents.proxy.ProxyServer;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

import java.lang.reflect.Type;

/** Ask the proxy to send a player to a backend of the requested type. */
@Getter
@RequiredArgsConstructor
public final class SendPlayerToServerRequest implements RPCRequest<ProxyServer> {
    private final @NotNull String originInstanceId;
    private final @NotNull String playerName;
    private final @NotNull ProtocolServerType targetServerType;

    @Override
    public @NotNull Type getResponseType() {
        return ProxyServer.class;
    }
}
