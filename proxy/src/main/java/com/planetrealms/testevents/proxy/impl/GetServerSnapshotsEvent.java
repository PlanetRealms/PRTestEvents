package com.planetrealms.testevents.proxy.impl;

import com.google.common.reflect.TypeToken;
import com.planetrealms.event.impl.rabbitmq.rpc.RPCEvent;
import com.planetrealms.protocol.server.ProtocolServerType;
import com.planetrealms.testevents.proxy.ServerSnapshot;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.lang.reflect.Type;
import java.util.List;

@Getter
@RequiredArgsConstructor
public final class GetServerSnapshotsEvent implements RPCEvent<List<ServerSnapshot>> {
    private final @NotNull String originServerId;
    private final @Nullable ProtocolServerType serverType;

    @Override
    public @NotNull Type getResponseType() {
        return new TypeToken<List<ServerSnapshot>>() {}.getType();
    }
}
