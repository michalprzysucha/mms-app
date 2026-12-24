package com.onemanarmy.mms.player.domain;

import lombok.Builder;

import java.util.UUID;

@Builder
public record PlayerStatistics(
        UUID id,
        UUID playerId,
        int victoriesCount,
        int lossesCount,
        int rating,
        int mmr
) {
}
