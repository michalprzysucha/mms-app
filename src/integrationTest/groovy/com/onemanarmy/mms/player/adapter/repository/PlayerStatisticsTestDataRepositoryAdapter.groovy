package com.onemanarmy.mms.player.adapter.repository

import org.springframework.beans.factory.annotation.Autowired
import org.springframework.stereotype.Component

@Component
class PlayerStatisticsTestDataRepositoryAdapter {

    @Autowired
    PlayerStatisticsJpaRepository playerStatisticsJpaRepository

    List<PlayerStatisticsEntitySample> findAllPlayerStatistics() {
        playerStatisticsJpaRepository.findAll()
                .collect { PlayerStatisticsEntitySample.fromEntity(it) }
    }
}
