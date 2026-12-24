package com.onemanarmy.mms.player.adapter.repository

import java.time.OffsetDateTime
import java.util.UUID

class PlayerEntitySample {
    UUID id = UUID.randomUUID()
    Long discordId = 123456789L
    String name = "Alpha"
    PlayerStatisticsEntitySample statistics = new PlayerStatisticsEntitySample()
    OffsetDateTime createdAt = OffsetDateTime.parse("2026-01-01T00:00:00Z")
    OffsetDateTime updatedAt = OffsetDateTime.parse("2026-01-01T00:00:00Z")

    static PlayerEntitySample fromEntity(PlayerEntity entity) {
        new PlayerEntitySample(
                id: entity.id,
                discordId: entity.discordId,
                name: entity.name,
                statistics: PlayerStatisticsEntitySample.fromEntity(entity.statistics),
                createdAt: entity.createdAt,
                updatedAt: entity.updatedAt)
    }

    PlayerEntity toEntity(PlayerStatisticsEntity persistedStatistics) {
        PlayerEntity.builder()
                .id(id)
                .discordId(discordId)
                .name(name)
                .statistics(persistedStatistics)
                .createdAt(createdAt)
                .updatedAt(updatedAt)
                .build()
    }
}
