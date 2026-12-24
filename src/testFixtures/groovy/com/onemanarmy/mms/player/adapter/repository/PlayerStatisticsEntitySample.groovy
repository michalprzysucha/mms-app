package com.onemanarmy.mms.player.adapter.repository

import java.time.OffsetDateTime
import java.util.UUID

class PlayerStatisticsEntitySample {
    UUID id = UUID.randomUUID()
    int victoriesCount = 0
    int lossesCount = 0
    int rating = 1000
    int mmr = 1000
    OffsetDateTime createdAt = OffsetDateTime.parse("2026-01-01T00:00:00Z")
    OffsetDateTime updatedAt = OffsetDateTime.parse("2026-01-01T00:00:00Z")

    static PlayerStatisticsEntitySample fromEntity(PlayerStatisticsEntity entity) {
        new PlayerStatisticsEntitySample(
                id: entity.id,
                victoriesCount: entity.victoriesCount,
                lossesCount: entity.lossesCount,
                rating: entity.rating,
                mmr: entity.mmr,
                createdAt: entity.createdAt,
                updatedAt: entity.updatedAt
        )
    }

    PlayerStatisticsEntity toEntity() {
        PlayerStatisticsEntity.builder()
                .id(id)
                .victoriesCount(victoriesCount)
                .lossesCount(lossesCount)
                .rating(rating)
                .mmr(mmr)
                .createdAt(createdAt)
                .updatedAt(updatedAt)
                .build()
    }
}
