package com.onemanarmy.mms.player.domain;

import lombok.Builder;

import java.util.UUID;

@Builder
public record Player(
        UUID id,
        Long discordId,
        String name,
        PlayerStatistics statistics
) {
}
