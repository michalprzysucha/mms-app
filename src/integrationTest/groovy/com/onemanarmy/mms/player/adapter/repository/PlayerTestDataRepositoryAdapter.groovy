package com.onemanarmy.mms.player.adapter.repository

import org.springframework.beans.factory.annotation.Autowired
import org.springframework.stereotype.Component

@Component
class PlayerTestDataRepositoryAdapter {

    @Autowired
    PlayerJpaRepository playerJpaRepository

    @Autowired
    PlayerStatisticsJpaRepository playerStatisticsJpaRepository

    void save(PlayerEntitySample sample) {
        PlayerStatisticsEntity statistics = playerStatisticsJpaRepository.save(sample.statistics.toEntity())
        playerJpaRepository.save(sample.toEntity(statistics))
    }

    List<PlayerEntitySample> findAllPlayers() {
        playerJpaRepository.findAll()
                .collect { PlayerEntitySample.fromEntity(it) }
    }

    List<PlayerStatisticsEntitySample> findAllPlayerStatistics() {
        playerStatisticsJpaRepository.findAll()
                .collect { PlayerStatisticsEntitySample.fromEntity(it) }
    }
}
