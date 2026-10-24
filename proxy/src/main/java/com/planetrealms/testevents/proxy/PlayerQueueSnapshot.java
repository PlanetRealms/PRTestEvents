package com.planetrealms.testevents.proxy;

import com.planetrealms.protocol.server.ProtocolServerType;
import org.jetbrains.annotations.Nullable;

public record PlayerQueueSnapshot(
        int position,
        @Nullable ProtocolServerType targetServerType
) {
}
