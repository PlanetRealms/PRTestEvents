package com.planetrealms.testevents.proxy.impl;

import com.google.common.reflect.TypeToken;
import com.planetrealms.event.impl.rabbitmq.rpc.RPCEvent;
import com.planetrealms.protocol.server.ProtocolServerType;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.lang.reflect.Type;
import java.util.List;
import java.util.Set;

@Getter
@RequiredArgsConstructor
public class GetRegisteredServersEvent implements RPCEvent<Set<String>> {
    private final @NotNull String originServerId;
    private final @Nullable List<ProtocolServerType> serverTypes;

    @Override
    public @NotNull Type getResponseType() {
        return new TypeToken<Set<String>>() {}.getType();
    }
}