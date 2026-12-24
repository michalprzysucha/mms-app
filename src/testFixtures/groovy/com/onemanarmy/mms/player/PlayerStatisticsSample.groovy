package com.onemanarmy.mms.player

import com.onemanarmy.mms.player.domain.PlayerStatistics

class PlayerStatisticsSample {
    static PlayerStatistics sample() {
        PlayerStatistics.builder()
                .id(UUID.randomUUID())
                .victoriesCount(0)
                .lossesCount(0)
                .rating(1000)
                .mmr(1000)
                .build()
    }
}
