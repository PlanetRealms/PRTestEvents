package com.planetrealms.testevents.proxy.impl;

import com.planetrealms.event.impl.rabbitmq.rpc.RPCEvent;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

import java.lang.reflect.Type;
import java.util.Set;

@Getter
@RequiredArgsConstructor
public class GetRegisteredServersEvent implements RPCEvent<Set<String>> {

    private final @NotNull String originServerId;

    @Override
    public @NotNull Type getResponseType() {
        return Set.class;
    }
}