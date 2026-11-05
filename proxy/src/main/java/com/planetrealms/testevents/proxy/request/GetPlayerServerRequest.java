package com.planetrealms.testevents.proxy.request;

import com.planetrealms.event.impl.rabbitmq.rpc.RPCRequest;
import com.planetrealms.testevents.proxy.ProxyServer;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

import java.lang.reflect.Type;

/** Query the proxy for the backend currently hosting a player. */
@Getter
@RequiredArgsConstructor
public final class GetPlayerServerRequest implements RPCRequest<ProxyServer> {
    private final @NotNull String originInstanceId;
    private final @NotNull String playerName;

    @Override
    public @NotNull Type getResponseType() {
        return ProxyServer.class;
    }
}
