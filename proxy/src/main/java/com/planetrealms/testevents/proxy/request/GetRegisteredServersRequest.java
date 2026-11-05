package com.planetrealms.testevents.proxy.request;

import com.google.gson.reflect.TypeToken;
import com.planetrealms.event.impl.rabbitmq.rpc.RPCRequest;
import com.planetrealms.protocol.server.ProtocolServerType;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.lang.reflect.Type;
import java.util.List;
import java.util.Set;

/** Query the proxy for registered backend server IDs. */
@Getter
@RequiredArgsConstructor
public final class GetRegisteredServersRequest implements RPCRequest<Set<String>> {
    private final @NotNull String originInstanceId;
    private final @Nullable List<ProtocolServerType> serverTypes;

    @Override
    public @NotNull Type getResponseType() {
        return new TypeToken<Set<String>>() { }.getType();
    }
}
