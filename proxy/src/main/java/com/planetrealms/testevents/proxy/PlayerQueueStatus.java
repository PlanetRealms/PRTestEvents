package com.planetrealms.testevents.proxy;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.Nullable;

@Getter
@RequiredArgsConstructor
public class PlayerQueueStatus {
    private final boolean queued;
    private final int position;
    private final @Nullable String targetType;
}